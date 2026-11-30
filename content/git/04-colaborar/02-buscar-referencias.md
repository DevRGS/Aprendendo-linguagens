# Buscar referências

Num time, as outras pessoas também enviam commits para o remoto. Para ver e usar esse trabalho, você precisa **trazê-lo** para o seu clone. Nesta aula você vai fazer isso em duas etapas separadas: primeiro **buscar** as novidades, sem mexer nos seus arquivos; depois, se estiver tudo certo, **integrá-las** à sua branch.

## `origin/main`: a última notícia que você tem do remoto

O seu clone guarda, além das suas branches, uma **cópia de referência** de cada branch do remoto. A cópia da `main` do remoto se chama **`origin/main`**. Ela funciona como uma anotação: "da última vez que conversei com o `origin`, a `main` dele estava neste commit".

| Nome | O que é | Quem move |
|---|---|---|
| `main` | a **sua** branch, onde você trabalha | você, com commits e merges |
| `origin/main` | a última posição **conhecida** da `main` do remoto | o Git, quando você busca novidades |

O `origin/main` **não se atualiza sozinho**. Se uma colega enviou commits há uma hora e você não buscou nada desde então, o seu `origin/main` está desatualizado. O `git status` diz "Your branch is up to date with 'origin/main'" ("sua branch está em dia com origin/main") com base nessa última notícia, que pode ser antiga.

## `git fetch`: buscar sem mexer em nada

**`git fetch origin`** conversa com o remoto, baixa os commits que você ainda não tem e **atualiza o `origin/main`**. Ele **não** altera a sua branch `main` nem os arquivos da pasta. É seguro rodá-lo a qualquer momento.

Depois do fetch, você pode ver o que chegou antes de decidir qualquer coisa:

| Comando | O que mostra |
|---|---|
| `git log --oneline main..origin/main` | os commits do remoto que ainda não estão na sua `main` |
| `git diff main origin/main` | o que mudou no conteúdo |
| `git status` | quantos commits a sua branch está atrás (ou à frente) |

Para integrar, use o merge que você conhece, indicando o `origin/main`: `git merge --ff-only origin/main`.

> [!NOTE]
> Você vai encontrar muito o comando **`git pull`**. Ele faz as duas etapas de uma vez: um `git fetch` seguido de um merge. É prático no dia a dia, mas esconde o momento de conferir o que chegou. Nesta aula, as etapas ficam separadas para você ver o que acontece em cada uma. Quando a sua branch também tem commits novos, o `git pull` pode pedir que você escolha como juntar o trabalho; a próxima aula mostra o que fazer nesse caso.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 14. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 14) && cd "$aula"
```

Neste cenário, a pessoa do clone `colega` já registrou e **enviou** para o remoto uma linha nova no `README.md`. O seu clone, `aluna`, ainda não sabe disso: rode `git status` e veja que ele se diz em dia, com base na última notícia, que já está velha.

```text
On branch main
Your branch is up to date with 'origin/main'.

nothing to commit, working tree clean
```

## E1 · Preveja e experimente

Preveja: depois do `git fetch`, o `README.md` da sua pasta vai mudar?

```bash
cat README.md
git fetch origin
git log --oneline main..origin/main
cat README.md
```

Saída esperada (os hashes serão outros):

```text
Abra o guia.
From ../central
   4c54b7f..b066618  main       -> origin/main
b066618 Esclarece a extensão
Abra o guia.
```

1. O primeiro **`cat README.md`** mostra a versão atual: só `Abra o guia.`.
2. **`git fetch origin`** busca as novidades. A resposta diz: "do `../central`, a `main` foi de `4c54b7f` para `b066618`, e o `origin/main` foi atualizado".
3. **`git log --oneline main..origin/main`** mostra o commit que chegou e ainda não está na sua `main`: `Esclarece a extensão`, feito pela colega.
4. O segundo **`cat README.md`** mostra **o mesmo conteúdo** de antes. O fetch só atualizou o `origin/main`; a sua `main` e os seus arquivos continuam no mesmo ponto.

Rode `git status` agora. Com a notícia atualizada, ele diz outra coisa:

```text
On branch main
Your branch is behind 'origin/main' by 1 commit, and can be fast-forwarded.
  (use "git pull" to update your local branch)
```

"Sua branch está 1 commit atrás de `origin/main` e pode avançar rapidamente."

## E2 · Investigue uma variação

Antes de integrar, compare o seu `README.md` com a versão que a colega enviou.

<details>
<summary>Ver solução comentada</summary>

```bash
git diff main origin/main -- README.md
```

```text
diff --git a/README.md b/README.md
index 8a2c68e..6271d1b 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Confira a extensão.
```

A diferença é a linha `Confira a extensão.`, acrescentada pela colega. É assim que você confere o trabalho de outras pessoas antes de trazê-lo para a sua branch.

</details>

## E3 · Aplique em outra situação

Integre o trabalho da colega à sua `main`, mas **só** se for possível avançar diretamente, sem criar commit de merge. Depois, confira o texto do arquivo.

<details>
<summary>Ver solução comentada</summary>

```bash
git merge --ff-only origin/main
cat README.md
```

```text
Updating 4c54b7f..b066618
Fast-forward
 README.md | 1 +
 1 file changed, 1 insertion(+)
Abra o guia.
Confira a extensão.
```

Como a sua `main` não tinha commits novos, ela pôde avançar até o `origin/main`. Agora o `README.md` traz a nova orientação, e o `git status` volta a dizer `Your branch is up to date with 'origin/main'`. Juntos, o `git fetch` e o merge fizeram o mesmo que um `git pull`, mas com uma conferência no meio.

</details>

## Resumo

- `origin/main` é a última posição **conhecida** da `main` do remoto. Ela só se atualiza quando você busca novidades.
- `git fetch origin` baixa os commits novos e atualiza o `origin/main`, sem alterar a sua branch nem os arquivos da pasta.
- `git log main..origin/main` e `git diff main origin/main` mostram o que chegou.
- `git merge --ff-only origin/main` integra o que chegou à sua branch.
- `git pull` faz `git fetch` e merge de uma vez.
- O `git status` compara a sua branch com a última notícia do remoto, que pode estar desatualizada.

[Preparação e fontes oficiais](#/git/referencia)
