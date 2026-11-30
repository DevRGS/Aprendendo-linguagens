# Inspecionar o status

Antes de registrar qualquer coisa no histórico, você precisa saber o que mudou: quais arquivos foram editados, quais são novos, quais já estão separados para o próximo registro. O comando que responde a essas perguntas é o **`git status`**, provavelmente o comando Git que você mais vai usar. Ele só consulta: nunca altera arquivos nem cria registros. Na dúvida, rode `git status`.

## As três áreas do Git

Para entender o que o `git status` mostra, é preciso conhecer as três "áreas" por onde uma mudança passa até virar histórico:

```text
 diretório de trabalho   →    índice (staging)    →    repositório (commits)
   o que está no disco        o que você separou        o que já foi registrado
   e você edita               para o próximo registro    no histórico
         │                          │                           │
       editar                   git add                    git commit
```

1. **Diretório de trabalho:** os arquivos como estão agora no disco, do jeito que você vê no editor.
2. **Índice** (em inglês, *index* ou *staging area*, "área de preparação"): guarda a versão de cada arquivo que vai compor o **próximo** commit. No começo, ela é igual à do último commit; quando você roda `git add`, a versão daquele arquivo no índice é atualizada. Você coloca coisas nele com `git add`, assunto da próxima aula.
3. **Repositório:** os commits já registrados. O commit em que você está trabalhando é chamado de **HEAD**; por enquanto, é o mais recente.

Uma comparação ajuda: pense em mandar uma encomenda pelo correio. O diretório de trabalho é a sua casa, com tudo espalhado. O índice é a caixa aberta em cima da mesa, onde você coloca só o que vai ser enviado. O commit é fechar a caixa, etiquetar e despachar. Depois de despachada, a encomenda não muda mais.

## Os estados de um arquivo

Do ponto de vista do Git, cada arquivo do diretório de trabalho está num destes estados:

| Estado | Significado |
|---|---|
| **Não rastreado** (*untracked*) | arquivo novo, que o Git nunca registrou nem preparou |
| **Rastreado e sem mudanças** | igual à versão do último commit; o `status` nem o menciona |
| **Modificado** (*modified*) | rastreado, mas editado desde o último commit, e a edição ainda não foi preparada |
| **Preparado** (*staged*) | a mudança foi colocada no índice e vai entrar no próximo commit |

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Se ainda não baixou o kit, siga o passo a passo da [aula 1](#/git/historico/identificar-o-repositorio). Abra o Bash na pasta do kit (a que contém `preparar.sh`) e prepare a aula 2. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 2) && cd "$aula"
```

> [!NOTE]
> No Windows, a própria linha de preparação (e, mais adiante, o `git add` e o `git commit -a`) pode mostrar avisos como `warning: in the working copy of 'README.md', LF will be replaced by CRLF the next time Git touches it`. Eles falam sobre o tipo de quebra de linha usado pelo Windows (CRLF) e pelo Linux e macOS (LF), que o Git for Windows converte automaticamente. Não são erros e podem ser ignorados nesta trilha.

Desta vez, o laboratório já vem com um repositório pronto: um arquivo `README.md`, com o texto `Abra o guia.`, já registrado num primeiro commit. A identidade de treino também já está configurada. Rode `git status` e confira o ponto de partida:

```text
On branch main
nothing to commit, working tree clean
```

"Nada para registrar, diretório de trabalho limpo": tudo o que está no disco é igual ao último commit.

## E1 · Preveja e experimente

Os comandos abaixo mexem em dois arquivos. Antes de rodar, preveja: em que estado cada um vai ficar?

```bash
echo 'Use um editor.' >> README.md
echo 'Rascunho' > notas.txt
git status --short
```

Saída esperada:

```text
 M README.md
?? notas.txt
```

O que cada linha fez:

- **`echo 'Use um editor.' >> README.md`** acrescenta uma linha no **final** do `README.md`. O `echo` escreve um texto, e o `>>` manda esse texto para o fim do arquivo. É o mesmo que abrir o arquivo no editor, digitar a linha no final e salvar.
- **`echo 'Rascunho' > notas.txt`** cria o arquivo `notas.txt` com o texto `Rascunho`. Com um `>` só, o arquivo é criado ou, se já existir, **substituído**.
- **`git status --short`** mostra o status na forma curta, com uma linha por arquivo.

> [!WARNING]
> Cuidado com a diferença entre `>>` e `>`: `>>` **acrescenta** no fim; `>` **apaga** o conteúdo anterior e escreve só o novo. Em arquivos importantes, um `>` no lugar errado apaga tudo.

### Lendo o status curto

Cada linha do status curto começa com **duas colunas** de símbolos, seguidas do nome do arquivo:

```text
 M README.md
││
│└── 2ª coluna: diretório de trabalho comparado com o índice
└─── 1ª coluna: índice comparado com o último commit
```

- **` M README.md`**: a primeira coluna está **vazia** (um espaço) e a segunda tem **M** (*modified*). O arquivo foi modificado no disco, e a mudança **ainda não foi preparada**.
- **`?? notas.txt`**: os dois pontos de interrogação são um marcador especial para arquivos **não rastreados**. O Git nunca viu esse arquivo.

Os símbolos mais comuns:

| Símbolo | Significado |
|---|---|
| `M` | modificado |
| `A` | adicionado (arquivo novo, preparado) |
| `D` | apagado (*deleted*) |
| `??` | não rastreado |

### O status completo

Sem o `--short`, o `git status` mostra a mesma informação em frases. Rode `git status`:

```text
On branch main
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
	modified:   README.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
	notas.txt

no changes added to commit (use "git add" and/or "git commit -a")
```

- **Changes not staged for commit** ("mudanças não preparadas para commit"): o `README.md` modificado.
- **Untracked files** ("arquivos não rastreados"): o `notas.txt`.
- As linhas entre parênteses são **dicas** do próprio Git, sugerindo os próximos comandos. Vale a pena lê-las.

A forma completa é mais fácil de entender no começo; a curta é mais rápida de ler quando há muitos arquivos.

## E2 · Investigue uma variação

Prepare **apenas** `notas.txt` com `git add notas.txt` e rode `git status --short` de novo. O que muda em cada linha?

<details>
<summary>Ver solução comentada</summary>

```bash
git add notas.txt
git status --short
```

```text
 M README.md
A  notas.txt
```

`notas.txt` passou a ter **A** na **primeira** coluna: um arquivo novo, adicionado ao índice, que vai entrar no próximo commit. O `README.md` não mudou: a edição dele continua só no disco, fora do índice, porque o `git add` foi feito apenas para `notas.txt`.

</details>

## E3 · Aplique em outra situação

Crie um arquivo `pendente.txt` com o texto `Conferir`. Antes de consultar o status, preveja quais serão os dois primeiros caracteres da linha dele.

<details>
<summary>Ver solução comentada</summary>

```bash
echo 'Conferir' > pendente.txt
git status --short
```

```text
 M README.md
A  notas.txt
?? pendente.txt
```

O novo arquivo aparece com `??`: o Git ainda não o rastreia. Repare que o status mostra os três estados ao mesmo tempo: um arquivo modificado e não preparado, um novo e preparado, e um novo e não rastreado.

</details>

## Resumo

- Uma mudança passa por três áreas: **diretório de trabalho** (o disco), **índice** (o que vai para o próximo commit) e **repositório** (os commits).
- `git status` mostra o estado dos arquivos e nunca altera nada. "working tree clean" significa que o disco é igual ao último commit.
- `git status --short` usa duas colunas: a 1ª compara o índice com o último commit; a 2ª compara o disco com o índice.
- ` M`: modificado e não preparado. `A `: novo e preparado. `??`: não rastreado.
- No Bash, `echo 'texto' >> arquivo` acrescenta no fim; `echo 'texto' > arquivo` substitui o conteúdo.

[Preparação e fontes oficiais](#/git/referencia)
