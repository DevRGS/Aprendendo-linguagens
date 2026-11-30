# Alternar entre versões

Na aula anterior, você criou branches. Agora vai **alternar** entre elas. Ao trocar de branch, o Git muda os arquivos da pasta para que fiquem iguais à versão daquela branch: arquivos aparecem, somem ou mudam de conteúdo. Isso permite experimentar uma proposta e voltar à versão original em segundos, sem copiar pastas.

## O que acontece numa troca de branch

O comando é **`git switch nome`** (sem o `-c`, porque a branch já existe). Ao rodá-lo, o Git:

1. faz o HEAD apontar para a branch `nome`;
2. atualiza os arquivos **rastreados** da pasta para a versão do commit para onde essa branch aponta.

```text
main:  README.md                    docs:  README.md
                                           editor.txt

git switch docs   →  editor.txt aparece na pasta
git switch main   →  editor.txt some da pasta (mas continua guardado na branch docs)
```

Nada é perdido. Quando o arquivo some da pasta, ele continua registrado nos commits da outra branch e volta quando você troca de novo.

## A pasta precisa estar "limpa"

Antes de trocar de branch, é bom que o `git status` diga `working tree clean`, isto é, que não haja edições pendentes. O que acontece se houver:

- Se a edição pendente **não conflita** com a outra branch, o Git leva a edição junto para a nova branch. Isso confunde: a edição não pertence a nenhuma das duas até você fazer um commit.
- Se a troca **apagaria** a sua edição, porque o mesmo arquivo é diferente na outra branch, o Git **se recusa** a trocar:

```text
error: Your local changes to the following files would be overwritten by checkout:
	README.md
Please commit your changes or stash them before you switch branches.
Aborting
```

A mensagem diz: "suas mudanças locais seriam sobrescritas; faça um commit ou guarde-as antes de trocar de branch". O Git protege o seu trabalho. A solução é fazer um commit com a edição ou, se não precisar dela, descartá-la com `git restore arquivo`.

> [!TIP]
> Crie o hábito: antes de cada `git switch`, rode `git status`. Se houver mudanças, decida o que fazer com elas primeiro.

## Lendo arquivos de outra branch sem trocar

Às vezes você só quer **espiar** um arquivo de outra branch. Para isso, não precisa trocar: `git show branch:arquivo` mostra o conteúdo, como você fez com commits antigos no módulo 2.

| Comando | O que faz |
|---|---|
| `git switch nome` | troca para uma branch que já existe |
| `git branch --show-current` | mostra só o nome da branch atual |
| `git ls-files` | lista os arquivos rastreados na versão atual |
| `git show branch:arquivo` | mostra um arquivo de outra branch, sem trocar |
| `git diff --name-only A B` | lista os arquivos que diferem entre as branches A e B |

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 10. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 10) && cd "$aula"
```

O laboratório tem duas branches. A `main` tem só o `README.md`. A `docs` tem um commit a mais, que acrescenta o arquivo `editor.txt`. Você começa na `main`. Confira com `git log --oneline --all --decorate`:

```text
5134d76 (docs) Descreve o editor
24dcae5 (HEAD -> main) Cria a primeira instrução
```

## E1 · Preveja e experimente

Preveja: depois de voltar para a `main`, o `editor.txt` ainda vai estar na pasta?

```bash
git switch docs
cat editor.txt
git switch main
git ls-files
```

Saída esperada:

```text
Switched to branch 'docs'
Use um editor.
Switched to branch 'main'
README.md
```

1. **`git switch docs`** troca para a branch `docs`. O `editor.txt` aparece na pasta.
2. **`cat editor.txt`** mostra o conteúdo: `Use um editor.`.
3. **`git switch main`** volta para a `main`. O Git remove o `editor.txt` da pasta, porque ele não existe nessa versão.
4. **`git ls-files`** lista os arquivos rastreados na versão atual: só o `README.md`. Um `ls` mostra o mesmo.

O `editor.txt` não foi apagado do projeto: ele continua guardado no commit da branch `docs`.

## E2 · Investigue uma variação

Leia o conteúdo do `editor.txt` **sem sair** da `main`, e confirme que você continua nela.

<details>
<summary>Ver solução comentada</summary>

```bash
git show docs:editor.txt
git branch --show-current
```

```text
Use um editor.
main
```

`git show docs:editor.txt` mostra o arquivo como está na branch `docs`, sem alterar a pasta nem trocar de branch. O `git branch --show-current` confirma que você continua na `main`.

</details>

## E3 · Aplique em outra situação

Registre um diagnóstico num arquivo novo, `teste.txt`, com o texto `Editor conferido.`, **só na branch `docs`**. Depois, comprove quais arquivos diferem entre `main` e `docs`.

<details>
<summary>Ver uma pista</summary>

Troque para `docs` antes de criar o arquivo; senão, o commit vai para a `main`. Depois, use `git diff --name-only main docs`.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git switch docs
echo 'Editor conferido.' > teste.txt
git add teste.txt
git commit -m 'Registra conferência do editor'
git diff --name-only main docs
```

```text
Switched to branch 'docs'
[docs ecf4800] Registra conferência do editor
 1 file changed, 1 insertion(+)
 create mode 100644 teste.txt
editor.txt
teste.txt
```

O commit entrou na branch `docs` (veja `[docs ...]` na resposta). O `git diff --name-only main docs` lista os dois arquivos que existem em `docs` e não em `main`: `editor.txt` e `teste.txt`.

</details>

## Resumo

- `git switch nome` troca para uma branch existente e atualiza os arquivos rastreados da pasta para a versão dela.
- Arquivos que somem numa troca continuam guardados nos commits da outra branch.
- Troque de branch com a pasta limpa. Se uma edição pendente fosse sobrescrita, o Git se recusa a trocar: faça um commit ou descarte a edição.
- `git branch --show-current` mostra a branch atual; `git ls-files` lista os arquivos rastreados.
- `git show branch:arquivo` lê um arquivo de outra branch sem trocar.
- `git diff --name-only A B` lista os arquivos diferentes entre duas branches.

[Preparação e fontes oficiais](#/git/referencia)
