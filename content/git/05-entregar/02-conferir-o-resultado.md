# Conferir o resultado

"Já corrigi" é uma frase que todo mundo já ouviu e que, às vezes, não era verdade: a correção ficou só no computador de quem a fez, ou foi enviada para a branch errada, ou o arquivo certo não foi incluído. Uma mensagem de commit dizendo "corrigido" é só uma pista. Para **entregar** de verdade, você precisa de **evidências** que outra pessoa possa repetir.

Nesta aula você vai conferir uma correção por três ângulos:

1. **Conteúdo:** o arquivo está como deveria?
2. **Histórico:** a correção está registrada num commit, e não só no disco?
3. **Publicação:** o remoto tem essa versão, para que o time a receba?

## Comparando o que importa

Cada pergunta tem uma comparação própria. A diferença entre elas está no que é comparado com o quê:

| Comando | Compara | Responde |
|---|---|---|
| `git diff HEAD origin/main` | o seu último commit × a última versão conhecida do remoto | o que eu registrei já está publicado? |
| `git diff` | o disco × o índice | tenho edições soltas, não registradas? |
| `git diff origin/main` | o disco × a última versão conhecida do remoto | o que está na minha pasta é o que foi publicado? |
| `git show origin/main:arquivo` | (só mostra) | qual é o conteúdo publicado? |

Lembre que `origin/main` é a última **notícia** que você tem do remoto. Antes de conferir, atualize essa notícia com `git fetch origin`.

## Código de saída: um "sim ou não" para scripts

Todo comando, ao terminar, devolve um número chamado **código de saída** (*exit code*). Por convenção, `0` significa sucesso, e qualquer outro número indica algo diferente. No Bash, o código do último comando fica na variável `$?`, que você vê com `echo $?`.

Sem opções, o `git diff` devolve `0` mesmo quando há diferenças. Com a opção **`--exit-code`**, ele passa a devolver:

- **`0`** quando **não há** diferença;
- **`1`** quando **há** diferença.

Isso transforma a comparação numa pergunta de sim ou não, que um script de verificação consegue usar automaticamente. É assim que ferramentas de conferência, como o verificador do projeto final desta trilha, sabem se uma entrega está certa.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 18. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 18) && cd "$aula"
```

Neste cenário, o kit já fez o que você fez na aula anterior: criou e **publicou** a reversão do commit com o erro. Você vai conferir, a partir das referências, se a correção está mesmo entregue. Confira o histórico com `git log --oneline`:

```text
3f8c781 Revert "Indica arquivo que ainda não existe"
3f6c4ed Indica arquivo que ainda não existe
d24a6f1 Cria a primeira instrução
```

## E1 · Preveja e experimente

```bash
git fetch origin
git diff --exit-code HEAD origin/main -- README.md
git show origin/main:README.md
git status --short
```

Saída esperada:

```text
Abra o guia.
```

A saída é curta, e cada silêncio é uma evidência:

1. **`git fetch origin`** atualiza a notícia do remoto. Não mostra nada porque não havia novidades.
2. **`git diff --exit-code HEAD origin/main -- README.md`** compara o seu último commit com a versão publicada. Não mostra nada: **não há diferença**. Rode `echo $?` logo depois e você verá `0`, o código de "sem diferenças". O que você registrou está publicado.
3. **`git show origin/main:README.md`** mostra o conteúdo publicado: `Abra o guia.`, a versão corrigida.
4. **`git status --short`** não mostra nada: não há edições soltas no disco.

Juntas, essas quatro respostas comprovam a entrega: o conteúdo está certo, está registrado e está publicado.

## E2 · Investigue uma variação

Acrescente uma linha local, sem registrar, com `echo 'Rascunho' >> README.md`. Repita a comparação `git diff HEAD origin/main -- README.md`. Por que ela continua vazia, se o arquivo mudou?

<details>
<summary>Ver solução comentada</summary>

```bash
echo 'Rascunho' >> README.md
git diff HEAD origin/main -- README.md
git diff -- README.md
```

```text
diff --git a/README.md b/README.md
index 8a2c68e..215ac0b 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Rascunho
```

O primeiro diff continua vazio porque compara **dois commits**: o seu `HEAD` e o `origin/main`. O rascunho está só no **disco**, e nenhum dos dois commits o contém. O segundo comando, `git diff -- README.md`, compara o disco com o índice e mostra a linha `Rascunho`. Cada comparação responde a uma pergunta diferente; escolher a errada pode esconder um problema.

</details>

## E3 · Aplique em outra situação

Faça uma única consulta que compare o arquivo **da sua pasta** com a versão **publicada** no remoto.

<details>
<summary>Ver solução comentada</summary>

```bash
git diff origin/main -- README.md
```

```text
diff --git a/README.md b/README.md
index 8a2c68e..215ac0b 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Rascunho
```

Com um commit só, o `git diff commit` compara esse commit com o disco. O resultado destaca a linha `Rascunho`: a sua pasta tem algo que não foi publicado. Agora você tem evidências separadas: `git diff HEAD origin/main` para o que foi registrado e `git diff origin/main` para o que está na pasta. Se quiser descartar o rascunho, use `git restore README.md`.

</details>

## Resumo

- Entregar é comprovar três coisas: o **conteúdo** está certo, está **registrado** num commit e está **publicado** no remoto.
- Atualize a notícia do remoto com `git fetch origin` antes de conferir.
- `git diff HEAD origin/main` compara o seu último commit com o publicado; `git diff` compara o disco com o índice; `git diff origin/main` compara o disco com o publicado.
- `git show origin/main:arquivo` mostra o conteúdo publicado.
- Todo comando devolve um **código de saída**, visível com `echo $?`. Com `--exit-code`, o `git diff` devolve `0` sem diferenças e `1` com diferenças.

[Preparação e fontes oficiais](#/git/referencia)
