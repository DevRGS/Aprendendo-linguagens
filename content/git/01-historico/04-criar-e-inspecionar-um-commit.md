# Criar e inspecionar um commit

Chegou a hora de fechar a caixa e despachar a encomenda. Nesta aula você vai criar **commits**, os registros que formam o histórico do projeto, e aprender a consultá-los com `git log` e `git show`.

## O que é um commit

Um **commit** é um registro permanente de **como o projeto estava** num momento. Ele guarda:

- uma **fotografia** de todos os arquivos rastreados, montada a partir do **índice**;
- o **autor** (nome e e-mail da identidade configurada) e a **data**;
- uma **mensagem**, escrita por você, explicando a mudança;
- uma referência ao **commit anterior**, chamado de **pai**.

Por causa dessa referência ao pai, os commits formam uma corrente, do mais antigo ao mais novo:

```text
[Cria a primeira instrução] ← [Explica a abertura do editor] ← [Define índice no glossário]
                                                                         ▲
                                                                    HEAD (o atual)
```

O **HEAD** indica onde você está: ele aponta para a branch atual e, por meio dela, para o commit em que você está trabalhando. Por enquanto, com uma linha só de commits, é o commit mais recente. Você vai ver esse nome o tempo todo.

### O hash: a identidade do commit

Cada commit recebe um identificador único, chamado **hash**: uma sequência de 40 letras e números, como `205300d0ced2583e378e7607d9957c077105dfc9`. Ele é calculado a partir de tudo o que o commit contém: os arquivos, a mensagem, o autor, a data e o pai. Na prática, os **primeiros 7 caracteres** (`205300d`) já bastam para identificar um commit, e é essa forma curta que o Git costuma mostrar.

Um mesmo commit tem **o mesmo hash em qualquer cópia** do repositório: é isso que permite a duas pessoas falarem do mesmo commit pelo hash. Mas os commits que **você** cria no laboratório são commits novos, feitos em outra data e hora. Como a data entra no cálculo, **os hashes do seu laboratório serão diferentes dos mostrados nesta aula**, mesmo repetindo os mesmos comandos. Isso é esperado.

### Boas mensagens de commit

A mensagem é para pessoas, inclusive para você daqui a seis meses. Algumas orientações simples:

- Escreva uma frase **curta** (até uns 50 caracteres) que diga **o que a mudança faz**: `Explica a abertura do editor`, `Corrige o link do guia`.
- Use o verbo no presente, como se completasse a frase "este commit...": "este commit **explica** a abertura do editor".
- Evite mensagens vagas, como `ajustes`, `teste` ou `mudanças`. Elas não ajudam ninguém a navegar no histórico.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 4. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 4) && cd "$aula"
```

O laboratório já tem um commit inicial com o `README.md`. Confira com `git log --oneline`:

```text
8e9ba13 Cria a primeira instrução
```

Cada linha do `git log --oneline` mostra um commit: o hash curto e a mensagem. Você vai produzir mais dois commits, cada um com um objetivo.

## E1 · Preveja e experimente

```bash
echo 'Abra o editor.' >> README.md
git add README.md
git commit -m 'Explica a abertura do editor'
git show --stat --oneline HEAD
```

Saída esperada (os hashes serão outros na sua máquina):

```text
[main 205300d] Explica a abertura do editor
 1 file changed, 1 insertion(+)
205300d Explica a abertura do editor
 README.md | 1 +
 1 file changed, 1 insertion(+)
```

Passo a passo:

1. Uma linha é acrescentada ao `README.md` e preparada com `git add`.
2. **`git commit -m 'Explica a abertura do editor'`** cria o commit com o conteúdo do índice. O `-m` informa a mensagem na própria linha. A resposta `[main 205300d] Explica a abertura do editor` diz: na branch `main`, foi criado o commit `205300d` com essa mensagem. A linha seguinte resume: "1 arquivo alterado, 1 linha inserida".
3. **`git show --stat --oneline HEAD`** mostra o commit atual (`HEAD`). O `--oneline` resume o cabeçalho numa linha, e o `--stat` lista os arquivos alterados: `README.md | 1 +` significa uma linha acrescentada no `README.md`.

Rode `git status` agora: o resultado volta a ser `nothing to commit, working tree clean`. Tudo o que estava preparado foi registrado, e o índice ficou igual ao novo commit.

> [!CAUTION]
> Se você rodar `git commit` **sem** o `-m`, o Git abre um editor de texto no terminal para você escrever a mensagem. Muitas vezes, esse editor é o **Vim**, que confunde quem nunca o usou. Para sair do Vim **sem** fazer o commit, pressione **Esc**, digite `:q!` e pressione **Enter**; o Git cancela o commit porque a mensagem ficou vazia. Para escrever a mensagem no Vim, pressione **i**, digite o texto, pressione **Esc**, digite `:wq` e **Enter**. Se o editor for o **Nano**, escreva a mensagem, salve com **Ctrl + O** e **Enter** e saia com **Ctrl + X**. Nesta trilha, use sempre o `-m`.

### Lendo o histórico com `git log`

O `git log` mostra os commits do mais novo para o mais antigo. Sem opções, ele mostra todos os detalhes:

```text
commit 205300d0ced2583e378e7607d9957c077105dfc9
Author: Lia do laboratório <lia@example.invalid>
Date:   Mon Nov 30 17:00:03 2026 -0300

    Explica a abertura do editor

commit 8e9ba137a2ea1903cb3c9e60f6eec4ad0b333794
Author: Lia do laboratório <lia@example.invalid>
Date:   Mon Nov 30 17:00:03 2026 -0300

    Cria a primeira instrução
```

Cada bloco é um commit, com o hash completo, o autor, a data e a mensagem. Para uma visão rápida, use `git log --oneline`.

> [!TIP]
> Quando a saída de `git log`, `git show` ou `git diff` não cabe na tela, o Git a abre num **paginador**: um visualizador em que você rola com as setas ou com a barra de espaço. O sinal de que ele está aberto é um `:` ou um `(END)` no canto de baixo. Para sair, pressione **q**.

## E2 · Investigue uma variação

Crie um arquivo `glossario.txt` com o texto `Índice: próxima fotografia.` e registre-o num commit **separado**, com uma mensagem que descreva só essa mudança.

<details>
<summary>Ver uma pista</summary>

São três passos: criar o arquivo com `echo ... > glossario.txt`, prepará-lo com `git add` e registrá-lo com `git commit -m`.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
echo 'Índice: próxima fotografia.' > glossario.txt
git add glossario.txt
git commit -m 'Define índice no glossário'
```

```text
[main 51943c5] Define índice no glossário
 1 file changed, 1 insertion(+)
 create mode 100644 glossario.txt
```

A linha `create mode 100644 glossario.txt` indica que o arquivo foi criado nesse commit (o número descreve as permissões de um arquivo comum). Separar o glossário da instrução em commits diferentes permite consultar, entender e, se preciso, desfazer cada mudança isoladamente.

</details>

## E3 · Aplique em outra situação

Descubra quais arquivos foram alterados pelos **dois últimos** commits, do mais novo para o mais antigo.

<details>
<summary>Ver uma pista</summary>

O `git log` aceita `-2` para mostrar só os dois últimos commits, e `--name-only` para listar os arquivos de cada um.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git log -2 --name-only --oneline
```

```text
51943c5 Define índice no glossário
glossario.txt
205300d Explica a abertura do editor
README.md
```

O glossário aparece primeiro, porque é o commit mais novo. Abaixo de cada commit, está o arquivo que ele alterou. Os hashes da sua máquina serão diferentes.

</details>

## Resumo

- Um **commit** registra uma fotografia do índice, com autor, data, mensagem e o commit anterior (pai).
- **HEAD** é o commit atual, o mais recente da linha em que você está.
- Cada commit tem um **hash** único, igual em qualquer cópia do repositório; os 7 primeiros caracteres costumam bastar. Os commits do seu laboratório são novos, por isso têm hashes diferentes dos da aula.
- `git commit -m 'mensagem'` cria o commit. Sem o `-m`, abre um editor: no Vim, **Esc** e `:q!` cancelam.
- Escreva mensagens curtas que digam o que a mudança faz.
- `git log` lista os commits do mais novo para o mais antigo; `--oneline` resume, `-2` limita, `--name-only` mostra os arquivos.
- `git show --stat HEAD` mostra o commit atual e os arquivos que ele alterou.
- No paginador, pressione **q** para sair.

[Preparação e fontes oficiais](#/git/referencia)
