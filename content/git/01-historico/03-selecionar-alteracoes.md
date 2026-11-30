# Selecionar alterações

Na aula anterior, você viu que existe o **índice**, uma área entre o disco e o histórico. Nesta aula você vai entender **por que** ele existe e como usá-lo com o comando **`git add`**, para escolher exatamente o que vai entrar no próximo commit.

## Por que não registrar tudo de uma vez?

Imagine que, numa mesma tarde, você corrigiu um erro de digitação no guia **e** começou um rascunho de anotações que ainda não está pronto. Se o Git registrasse tudo o que mudou na pasta de uma vez, o commit misturaria uma correção pronta com um rascunho pela metade.

O índice resolve isso. Ele funciona como a caixa da encomenda, da aula anterior: você escolhe, arquivo por arquivo, o que vai na caixa. O que não for colocado nela continua no disco, intacto, esperando o momento certo.

Essa separação permite que **cada commit tenha um único objetivo**, com uma mensagem clara. Um histórico assim é muito mais fácil de entender e de desfazer, se for preciso.

## `git add`: colocando uma mudança no índice

`git add caminho` copia o **conteúdo atual** do arquivo para o índice. A partir daí, aquela versão do arquivo está preparada para o próximo commit.

```text
README.md editado no disco  ──git add README.md──►  essa versão do README.md vai para o índice
```

Algumas formas de usar:

| Comando | O que prepara |
|---|---|
| `git add README.md` | só o arquivo `README.md` |
| `git add README.md notas.txt` | os dois arquivos indicados |
| `git add textos/` | tudo o que mudou dentro da pasta `textos` |
| `git add .` | tudo o que mudou na pasta atual e nas subpastas |

> [!WARNING]
> `git add .` é prático, mas prepara **tudo**, inclusive rascunhos e arquivos que você não queria registrar. No começo, prefira indicar os arquivos pelo nome e confira com `git status` antes do commit.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio) se ainda não o baixou) e prepare a aula 3. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 3) && cd "$aula"
```

O laboratório tem o `README.md` com `Abra o guia.`, já registrado no primeiro commit. Você vai trabalhar com dois arquivos, que terão destinos diferentes: um vai para o próximo commit, o outro continua como rascunho.

## E1 · Preveja e experimente

Preveja: depois destes comandos, quais arquivos estarão no índice?

```bash
echo 'Leia primeiro.' >> README.md
echo 'Revisar depois.' > notas.txt
git add README.md
git diff --cached --name-only
```

Saída esperada:

```text
README.md
```

1. As duas primeiras linhas alteram o `README.md` e criam `notas.txt`, como na aula anterior.
2. `git add README.md` prepara **só** o `README.md`.
3. `git diff --cached --name-only` lista os arquivos com mudanças **preparadas**, isto é, cuja versão no índice é diferente da do último commit. São as mudanças que o próximo commit vai registrar. O `--cached` diz "compare o índice com o último commit", e o `--name-only` pede só os nomes.

A lista tem apenas `README.md`. O rascunho `notas.txt` continua na pasta, como não rastreado. Confira com `git status --short`:

```text
M  README.md
?? notas.txt
```

Repare que agora o `M` do `README.md` está na **primeira** coluna: a modificação está preparada. Na aula anterior, sem o `git add`, ele estava na segunda.

> [!NOTE]
> No Windows, lembre que o `git add` e o `git commit -a` podem mostrar o aviso `LF will be replaced by CRLF`, explicado na aula 2. Ele não é um erro.

## E2 · Investigue uma variação

Depois de preparar o `README.md`, acrescente outra linha a ele com `echo 'Segunda linha.' >> README.md`. A nova linha já está no índice? Confira com `git status --short` e `git diff`.

<details>
<summary>Ver solução comentada</summary>

```bash
echo 'Segunda linha.' >> README.md
git status --short
```

```text
MM README.md
?? notas.txt
```

Agora o `README.md` tem **M nas duas colunas**. A primeira diz que há uma versão preparada, diferente do último commit; a segunda diz que o disco mudou de novo **depois** do `git add`. O `git diff`, sem opções, mostra o que está no disco e ainda não foi preparado:

```text
diff --git a/README.md b/README.md
index a879deb..f57d68a 100644
--- a/README.md
+++ b/README.md
@@ -1,2 +1,3 @@
 Abra o guia.
 Leia primeiro.
+Segunda linha.
```

Só a `Segunda linha.` aparece com `+`, porque ela é a única diferença entre o disco e o índice. O índice guarda o conteúdo do arquivo **no momento do `git add`**, como uma foto; editar o arquivo depois não atualiza a foto. Para incluir a nova linha no próximo commit, rode `git add README.md` de novo. O módulo 2 explica em detalhes como ler a saída do `git diff`.

</details>

## E3 · Aplique em outra situação

Agora prepare também o `notas.txt` e confira os nomes dos arquivos que vão entrar no próximo commit.

<details>
<summary>Ver solução comentada</summary>

```bash
git add notas.txt
git diff --cached --name-only
```

```text
README.md
notas.txt
```

Os dois nomes aparecem. Se você não repetiu o `git add README.md` no E2, a `Segunda linha.` continua fora do índice, mesmo com o arquivo listado: o que está preparado é a versão do `README.md` do primeiro `git add`.

</details>

> [!TIP]
> Preparou algo por engano? `git restore --staged arquivo` tira o arquivo do índice e mantém a edição no disco. Você vai usar esse comando no módulo 2.

## Resumo

- O índice permite escolher o que vai para o próximo commit, para que cada commit tenha um objetivo só.
- `git add caminho` copia o conteúdo **atual** do arquivo para o índice. Editar o arquivo depois exige um novo `git add`.
- `git add .` prepara tudo o que mudou; use com cuidado.
- `git diff --cached --name-only` lista os arquivos preparados.
- No status curto, `M ` (M na 1ª coluna) é uma mudança preparada; `MM` indica uma versão preparada e outra edição mais nova no disco.
- `git restore --staged arquivo` desfaz o `git add`, sem perder a edição.

[Preparação e fontes oficiais](#/git/referencia)
