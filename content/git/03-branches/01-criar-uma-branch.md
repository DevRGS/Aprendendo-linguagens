# Criar uma branch

Até agora, todos os seus commits formaram uma única fila, um depois do outro. Mas imagine que você quer experimentar uma ideia, como reorganizar o guia inteiro, sem bagunçar a versão que já funciona. Ou que duas pessoas precisam trabalhar ao mesmo tempo em partes diferentes do projeto. Nesses casos, você precisa de **linhas de trabalho paralelas**. No Git, elas se chamam **branches** (em português, "ramos"). Neste módulo, você vai criar branches, alternar entre elas, juntá-las e resolver conflitos.

## O que é uma branch

Uma **branch** é uma linha de desenvolvimento com nome. Tecnicamente, ela é só uma **etiqueta** que aponta para um commit. Quando você faz um commit novo, a etiqueta da branch em que você está **avança** para ele.

Você já usa uma branch desde a primeira aula: a **`main`**, a linha principal do projeto. Ao criar uma branch nova, as duas começam apontando para o mesmo commit:

```text
                      main
                       │
[Cria a primeira instrução]
                       │
                    sumario   ← branch nova, criada agora
```

Ao fazer um commit na branch `sumario`, só a etiqueta dela avança. A `main` fica onde estava:

```text
                      main
                       │
[Cria a primeira instrução] ← [Inicia o sumário]
                                     │
                                  sumario  ← HEAD
```

E o **HEAD**? Como você viu na aula 4, ele aponta para a **branch em que você está agora** e, por meio dela, para o commit atual. É por isso que só a branch ativa avança quando você faz um commit. Ao trocar de branch, o HEAD passa a apontar para a outra, e o "commit atual" pode deixar de ser o mais recente do repositório.

Uma comparação: pense num documento compartilhado em que você faz uma cópia para testar mudanças, sem mexer no original. A diferença é que, no Git, a cópia não duplica os arquivos: ela reaproveita todo o histórico anterior, e criar uma branch é instantâneo. Na aula 11, você vai ver como levar as mudanças de uma branch para outra.

## Comandos

| Comando | O que faz |
|---|---|
| `git branch` | lista as branches; a atual aparece com `*` |
| `git switch -c nome` | **cria** a branch `nome`, a partir do commit atual, e passa a trabalhar nela |
| `git switch -c nome main` | cria a branch `nome` a partir de `main`, não importa onde você esteja |
| `git log --oneline --decorate` | mostra os commits com as etiquetas das branches |
| `git log --oneline --all --graph` | desenha todas as branches, com as linhas de ligação |

> [!NOTE]
> Em muitos tutoriais, você vai encontrar `git checkout -b nome` no lugar de `git switch -c nome`. Os dois fazem a mesma coisa. O `git switch` existe desde o Git 2.23 e é mais fácil de entender, porque o `git checkout` faz várias tarefas diferentes.

Para nomes de branch, prefira palavras curtas, sem espaços nem acentos, com hífen separando palavras: `sumario`, `corrige-link`, `nova-introducao`.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 9. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 9) && cd "$aula"
```

O laboratório começa na branch `main`, com um único commit. Confira com `git branch`:

```text
* main
```

Você vai criar uma branch curta para propor um sumário para o guia.

## E1 · Preveja e experimente

Preveja: depois do commit, as branches `main` e `sumario` vão apontar para o mesmo commit?

```bash
git switch -c sumario
echo '1. Introdução' > sumario.txt
git add sumario.txt
git commit -m 'Inicia o sumário'
git log --oneline --decorate -2
```

Saída esperada (os hashes serão outros):

```text
Switched to a new branch 'sumario'
[sumario 194df45] Inicia o sumário
 1 file changed, 1 insertion(+)
 create mode 100644 sumario.txt
194df45 (HEAD -> sumario) Inicia o sumário
24dcae5 (main) Cria a primeira instrução
```

1. **`git switch -c sumario`** cria a branch e muda para ela: "trocou para uma branch nova, 'sumario'".
2. O commit é feito como sempre. Repare que a resposta agora diz `[sumario 194df45]`: o commit entrou na branch `sumario`.
3. No **`git log --oneline --decorate -2`**, as etiquetas entre parênteses mostram onde cada branch está. `HEAD -> sumario` indica que você está em `sumario`, e ela aponta para o commit novo. A `main` continua no commit anterior: ela não sabe nada sobre o sumário.

Rode `git branch` e confira o `*` na branch atual:

```text
  main
* sumario
```

## E2 · Investigue uma variação

Sem sair da branch `sumario`, descubra quais arquivos existem na branch `main`.

<details>
<summary>Ver uma pista</summary>

`git ls-tree --name-only nome-da-branch` lista os arquivos registrados no commit para onde a branch aponta.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git ls-tree --name-only main
```

```text
README.md
```

A `main` tem só o `README.md`. O `sumario.txt` existe apenas na branch `sumario`, porque foi registrado depois da criação dela. Cada branch tem a sua própria versão do projeto.

</details>

## E3 · Aplique em outra situação

Crie uma segunda branch, chamada `revisao`, a partir da versão original, que está em `main`, e não a partir do sumário. Comprove que ela começa igual à `main`.

<details>
<summary>Ver solução comentada</summary>

```bash
git switch -c revisao main
git diff main HEAD
```

```text
Switched to a new branch 'revisao'
```

`git switch -c revisao main` cria a branch `revisao` apontando para o mesmo commit da `main`. O `git diff main HEAD` não mostra nada, porque as duas versões são iguais. Para ver todas as branches desenhadas, use `git log --oneline --all --graph --decorate`:

```text
* 194df45 (sumario) Inicia o sumário
* 24dcae5 (HEAD -> revisao, main) Cria a primeira instrução
```

Agora existem três branches: `main` e `revisao` no commit original, e `sumario` um commit à frente.

</details>

## Resumo

- Uma **branch** é uma linha de trabalho com nome: uma etiqueta que aponta para um commit e avança a cada commit novo.
- A branch principal se chama `main`. **HEAD** indica em qual branch você está.
- `git switch -c nome` cria uma branch e muda para ela; `git switch -c nome main` cria a partir de `main`.
- `git branch` lista as branches, com `*` na atual.
- `git log --oneline --decorate` mostra as etiquetas; com `--all --graph`, desenha todas as branches.
- `git checkout -b nome` é a forma antiga de `git switch -c nome`.

[Preparação e fontes oficiais](#/git/referencia)
