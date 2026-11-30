# Reverter um commit publicado

Erros acontecem. Um commit com uma instrução errada foi registrado e, pior, já foi **enviado** para o remoto. Outras pessoas podem ter buscado esse commit e começado a trabalhar em cima dele. Como desfazer o erro sem bagunçar o histórico de todo mundo?

Neste último módulo, você vai aprender a entregar um trabalho com segurança: corrigir erros publicados, conferir o resultado, marcar uma versão e provar que outra pessoa consegue reproduzi-la. Nesta aula, o primeiro passo: **reverter** um commit.

## Desfazer sem apagar: `git revert`

O **`git revert`** desfaz o efeito de um commit **criando um commit novo**, que faz exatamente o contrário. Se o commit original acrescentou uma linha, o commit de reversão remove essa linha. Se o original removeu algo, a reversão põe de volta.

```text
Antes:
[Cria a primeira instrução] ← [Indica arquivo que ainda não existe]   ← main

Depois de git revert HEAD:
[Cria a primeira instrução] ← [Indica arquivo que ainda não existe] ← [Revert "Indica arquivo..."]   ← main
```

Repare que **nada é apagado**: o commit com o erro continua no histórico, e a correção aparece logo depois, com uma mensagem que diz o que foi revertido. Isso tem duas vantagens:

- Quem já tinha buscado o commit errado só precisa buscar o commit novo, como qualquer outra novidade. Ninguém tem o histórico "puxado de baixo dos pés".
- O histórico conta a verdade: houve um erro e ele foi corrigido. Qualquer pessoa consegue ver o que aconteceu e quando.

> [!CAUTION]
> Você vai encontrar na internet comandos como `git reset --hard` para "voltar no tempo". Eles **apagam** commits da sua branch, reescrevendo o histórico. Num commit que ainda não foi enviado, isso pode até ser aceitável. Num commit **já publicado**, o histórico do seu clone fica diferente do histórico do remoto, e corrigir isso exige `git push --force`, que apaga o trabalho das outras pessoas. Para commits publicados, use `git revert`.

O `git revert` normalmente abre o editor para você confirmar a mensagem do commit novo. A opção **`--no-edit`** aceita a mensagem padrão, `Revert "mensagem original"`, sem abrir o editor.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 17. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 17) && cd "$aula"
```

No cenário do time simulado, a instrução mais recente do guia aponta para um arquivo que não existe, e esse commit já foi enviado ao remoto. Confira o problema com `cat README.md` antes de corrigi-lo:

```text
Abra o guia.
Use o arquivo ausente.
```

## E1 · Preveja e experimente

Preveja: depois da reversão, o commit com o erro ainda vai aparecer no `git log`?

```bash
git show -1 --oneline
git revert --no-edit HEAD
cat README.md
git log -2 --oneline
```

Saída esperada (hashes e data serão outros):

```text
3f6c4ed Indica arquivo que ainda não existe
diff --git a/README.md b/README.md
index 8a2c68e..856058c 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Use o arquivo ausente.
[main 3f8c781] Revert "Indica arquivo que ainda não existe"
 Date: Mon Nov 30 17:10:14 2026 -0300
 1 file changed, 1 deletion(-)
Abra o guia.
3f8c781 Revert "Indica arquivo que ainda não existe"
3f6c4ed Indica arquivo que ainda não existe
```

1. **`git show -1 --oneline`** mostra o último commit e o que ele fez: acrescentou `Use o arquivo ausente.`. É sempre bom confirmar qual commit você vai reverter.
2. **`git revert --no-edit HEAD`** cria o commit de reversão para o `HEAD`. A resposta mostra a mensagem automática e o resumo: `1 deletion(-)`, uma linha removida, o contrário do commit original.
3. **`cat README.md`** confirma: o guia voltou a ter só `Abra o guia.`.
4. **`git log -2 --oneline`** mostra que os **dois** commits estão no histórico: o erro e a reversão.

Rode `git status`. A reversão ainda não foi publicada:

```text
On branch main
Your branch is ahead of 'origin/main' by 1 commit.
  (use "git push" to publish your local commits)
```

"Sua branch está 1 commit à frente de `origin/main`." A correção existe no seu clone, mas o time ainda vê o erro no remoto.

## E2 · Investigue uma variação

Compare a versão atual do `README.md` com a versão de **antes** do erro, dois commits atrás. Elas são iguais?

<details>
<summary>Ver solução comentada</summary>

```bash
git diff HEAD~2 HEAD -- README.md
```

O comando não mostra nada: não há diferença entre as duas versões. O conteúdo voltou a ser idêntico ao de antes do erro, mesmo com dois commits a mais no histórico.

</details>

## E3 · Aplique em outra situação

Envie a correção para o remoto e confirme que ela chegou, olhando a partir do clone da colega.

<details>
<summary>Ver solução comentada</summary>

```bash
git push origin main
git -C ../colega fetch origin
git -C ../colega show origin/main:README.md
```

```text
To ../central.git
   3f6c4ed..3f8c781  main -> main
From /tmp/tmp.Xy12AbC/aluna/../central
   d24a6f1..3f8c781  main       -> origin/main
Abra o guia.
```

O push publicou a reversão. Como é um commit novo, que só se soma ao histórico, o envio é aceito sem precisar de força. A colega busca as novidades como sempre e vê a versão corrigida do guia. Na resposta do fetch dela, o salto vai do commit inicial direto para a reversão, porque ela nunca tinha buscado o commit com o erro; os dois chegam juntos.

</details>

## Resumo

- `git revert commit` desfaz o efeito de um commit **criando um commit novo** com a mudança contrária.
- O commit errado continua no histórico, e a correção aparece depois dele. Ninguém perde trabalho.
- `--no-edit` aceita a mensagem padrão, `Revert "..."`, sem abrir o editor.
- Para commits já publicados, use `git revert`, nunca `git reset` seguido de `git push --force`.
- Depois de reverter, envie a correção com `git push`.

[Preparação e fontes oficiais](#/git/referencia)
