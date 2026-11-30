# Diretório de trabalho e índice

No módulo anterior, você viu que uma mudança passa por três áreas: o disco, o índice e o histórico. Isso tem uma consequência que surpreende no começo: **o mesmo arquivo pode ter três conteúdos diferentes ao mesmo tempo**, um em cada área. Neste módulo, você vai aprender a comparar essas versões. Nesta aula, o foco é o comando **`git diff`** e a leitura do resultado dele.

## Três versões do mesmo arquivo

Imagine que você acrescentou uma linha ao `README.md`, preparou essa mudança com `git add` e, depois, acrescentou mais uma linha, sem preparar. Agora existem três versões do arquivo:

```text
   HEAD (último commit)        índice (preparado)          disco (diretório de trabalho)
   ┌──────────────┐            ┌──────────────┐            ┌──────────────┐
   │ Abra o guia. │            │ Abra o guia. │            │ Abra o guia. │
   │              │            │ Passo A      │            │ Passo A      │
   │              │            │              │            │ Passo B      │
   └──────────────┘            └──────────────┘            └──────────────┘
          ▲                            ▲                           ▲
          └── git diff --cached ───────┘─────── git diff ──────────┘
```

Cada comparação tem um comando:

| Comando | Compara | Responde à pergunta |
|---|---|---|
| `git diff` | disco × índice | "o que eu mudei e **ainda não preparei**?" |
| `git diff --cached` | índice × último commit | "o que **vai entrar** no próximo commit?" |
| `git diff HEAD` | disco × último commit | "o que mudou desde o último commit, preparado ou não?" |

O `--staged` é um sinônimo de `--cached`: `git diff --staged` faz exatamente o mesmo.

## Como ler um diff

A saída do `git diff` segue um formato padrão, chamado de *patch*. Veja um exemplo comentado:

```text
diff --git a/README.md b/README.md       ← qual arquivo está sendo comparado
index 2a2df52..6f9471f 100644            ← identificadores internos das duas versões (pode ignorar)
--- a/README.md                          ← "a" é a versão de antes
+++ b/README.md                          ← "b" é a versão de depois
@@ -1,2 +1,3 @@                          ← onde fica o trecho: linhas 1-2 antes, 1-3 depois
 Abra o guia.                            ← linha sem sinal: contexto, igual nas duas versões
 Passo A                                 ← contexto
+Passo B                                 ← "+": linha que existe só na versão de depois
```

O que importa no dia a dia:

- Linhas que começam com **`+`** foram **acrescentadas**.
- Linhas que começam com **`-`** foram **removidas**. Uma linha alterada aparece como uma remoção seguida de uma adição.
- Linhas que começam com **espaço** são **contexto**: aparecem só para você saber onde a mudança está.
- A linha com **`@@`** indica a posição do trecho no arquivo.

Se o `git diff` não mostra nada, não há diferença entre as duas versões comparadas.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 5. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 5) && cd "$aula"
```

O laboratório começa com o `README.md` contendo `Abra o guia.`, já registrado num commit. Você vai criar as três versões do diagrama acima e compará-las antes de registrar qualquer mudança.

## E1 · Preveja e experimente

Antes de rodar, preveja: qual linha cada um dos dois `git diff` vai marcar com `+`?

```bash
echo 'Passo A' >> README.md
git add README.md
echo 'Passo B' >> README.md
git diff -- README.md
git diff --cached -- README.md
```

Saída esperada:

```text
diff --git a/README.md b/README.md
index 2a2df52..6f9471f 100644
--- a/README.md
+++ b/README.md
@@ -1,2 +1,3 @@
 Abra o guia.
 Passo A
+Passo B
diff --git a/README.md b/README.md
index 8a2c68e..2a2df52 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Passo A
```

São dois diffs, um depois do outro:

1. **`git diff -- README.md`** compara o disco com o índice. O índice já tem o `Passo A`, então a única diferença é o **`Passo B`**, acrescentado depois do `git add`.
2. **`git diff --cached -- README.md`** compara o índice com o último commit. O commit só tem `Abra o guia.`, então a diferença é o **`Passo A`**: é isso que entraria num commit feito agora.

O `--` antes do nome do arquivo separa as opções do comando dos caminhos dos arquivos. Ele é opcional na maioria dos casos, mas evita confusão quando um arquivo tem um nome parecido com uma opção ou com uma branch.

O `git status --short` resume a situação com `MM README.md`: há uma versão preparada (1ª coluna) e outra edição, mais nova, no disco (2ª coluna).

## E2 · Investigue uma variação

Veja o conteúdo **completo** da versão que está no índice, sem abrir o arquivo no editor (o editor mostra a versão do disco).

<details>
<summary>Ver uma pista</summary>

O `git show` aceita a forma `:arquivo`, com dois-pontos na frente, para mostrar o conteúdo que está no índice.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git show :README.md
```

```text
Abra o guia.
Passo A
```

O prefixo `:` pede "a versão deste arquivo que está no índice". Ela termina em `Passo A`; o `Passo B` só existe no disco. Para ver a versão do disco, use `cat README.md`, que mostra as três linhas.

</details>

## E3 · Aplique em outra situação

Preveja o conteúdo do `README.md` num commit criado agora. Depois, crie o commit e confira sua previsão.

<details>
<summary>Ver solução comentada</summary>

```bash
git commit -m 'Registra passo A'
git show HEAD:README.md
```

```text
[main 61fa8f6] Registra passo A
 1 file changed, 1 insertion(+)
Abra o guia.
Passo A
```

O commit registra o **índice**, não o disco. Por isso, a versão registrada termina em `Passo A`. A forma `HEAD:README.md` pede "o conteúdo do `README.md` no commit HEAD". O `Passo B` continua no disco, como uma modificação ainda não preparada: o `git status --short` agora mostra ` M README.md`.

</details>

## Resumo

- Um arquivo pode ter três versões: no último commit (HEAD), no índice e no disco.
- `git diff` compara disco × índice; `git diff --cached` (ou `--staged`) compara índice × último commit; `git diff HEAD` compara disco × último commit.
- Num diff, `+` é linha acrescentada, `-` é linha removida e espaço é contexto. `@@` indica a posição.
- `git show :arquivo` mostra a versão do índice; `git show HEAD:arquivo` mostra a versão do último commit.
- O commit registra o índice. O que está só no disco fica de fora.

[Preparação e fontes oficiais](#/git/referencia)
