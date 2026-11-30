# Comparar mudanças preparadas

Um commit é permanente: depois de registrado e compartilhado, ele fica no histórico. Por isso, antes de cada `git commit`, vale a pena fazer uma revisão rápida, como reler um e-mail antes de enviar. Essa revisão responde a duas perguntas:

1. **Quais arquivos** vão entrar no commit?
2. **O que muda** dentro de cada um?

Só o nome do arquivo não basta: ver `README.md` na lista não revela se a instrução nova está certa, se há um erro de digitação ou se uma linha importante foi apagada por engano. Nesta aula você vai montar uma rotina de revisão e aprender a corrigir o índice antes do commit.

## A rotina de revisão

Três comandos, do mais resumido ao mais detalhado:

| Comando | O que mostra |
|---|---|
| `git status --short` | todos os arquivos com mudanças, preparadas ou não |
| `git diff --cached --stat` | só os arquivos **preparados**, com a quantidade de linhas acrescentadas e removidas |
| `git diff --cached` | o conteúdo exato das mudanças preparadas, linha por linha |

O `--stat` dá uma visão geral; o diff completo permite ler cada linha. O `git status` ajuda a perceber o que ficou **de fora**: um arquivo que deveria entrar e não foi preparado, ou um rascunho que você não pretende registrar.

## Corrigindo o índice antes do commit

Se a revisão mostrar algo preparado por engano, tire do índice com:

```text
git restore --staged arquivo
```

Esse comando desfaz o `git add`: o arquivo deixa de estar preparado, mas **a edição continua no disco**. Nada se perde.

> [!CAUTION]
> Não confunda com `git restore arquivo`, **sem** o `--staged`. Essa forma descarta a edição do disco e volta o arquivo para a versão do índice. A mudança não preparada é perdida e não há como recuperá-la pelo Git. Use-a só quando quiser mesmo jogar fora uma edição.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 6. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 6) && cd "$aula"
```

Neste laboratório, o script já fez duas coisas por você: acrescentou uma linha nova ao `README.md` e a **preparou** com `git add`, e criou um rascunho `notas.txt` sem prepará-lo. Você vai revisar a situação como se fosse fazer um commit.

## E1 · Preveja e experimente

```bash
git diff --cached --stat
git diff --cached -- README.md
git status --short
```

Saída esperada:

```text
 README.md | 1 +
 1 file changed, 1 insertion(+)
diff --git a/README.md b/README.md
index 8a2c68e..d87441b 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Confira a pasta.
M  README.md
?? notas.txt
```

Leia cada parte:

1. **`git diff --cached --stat`**: um arquivo preparado, o `README.md`, com uma linha acrescentada (`1 +`).
2. **`git diff --cached -- README.md`**: a linha acrescentada é `Confira a pasta.`. Agora você sabe exatamente o que vai entrar no commit.
3. **`git status --short`**: além do `README.md` preparado (`M ` na 1ª coluna), existe o `notas.txt` não rastreado (`??`). Ele **não** está no índice e não entraria num commit feito agora. O `git diff --cached` não o mostra, porque só olha o que está preparado.

## E2 · Investigue uma variação

Retire o `README.md` do índice e confira duas coisas: a linha `Confira a pasta.` continua no arquivo? E o que o `git diff --cached` mostra agora?

<details>
<summary>Ver solução comentada</summary>

```bash
git restore --staged README.md
cat README.md
git diff --cached
git status --short
```

```text
Abra o guia.
Confira a pasta.
 M README.md
?? notas.txt
```

- O `cat` mostra que a linha **continua no arquivo**: o `git restore --staged` só tirou a mudança do índice.
- O `git diff --cached` não mostra nada: o índice voltou a ser igual ao último commit, e nada seria registrado agora.
- No status, o `M` passou para a **segunda** coluna: o `README.md` está modificado, mas não preparado.

</details>

## E3 · Aplique em outra situação

Agora você decidiu que o próximo commit deve conter **apenas o rascunho** `notas.txt`. Prepare-o e comprove, com um comando de revisão, que só ele entraria no commit.

<details>
<summary>Ver solução comentada</summary>

```bash
git add notas.txt
git diff --cached --name-only
```

```text
notas.txt
```

Só `notas.txt` aparece na lista de preparados. O `README.md` modificado continua fora do índice, no disco, esperando outro commit. Confira com `git status --short`, que mostra ` M README.md` e `A  notas.txt`.

</details>

## Resumo

- Revise antes de cada commit: **quais arquivos** entram e **o que muda** em cada um.
- `git diff --cached --stat` resume os preparados; `git diff --cached` mostra o conteúdo; `git status --short` revela também o que ficou de fora.
- `git restore --staged arquivo` tira o arquivo do índice e mantém a edição no disco.
- `git restore arquivo`, sem `--staged`, **descarta** a edição do disco. Cuidado.

[Preparação e fontes oficiais](#/git/referencia)
