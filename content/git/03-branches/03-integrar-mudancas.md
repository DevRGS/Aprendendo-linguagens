# Integrar mudanças

Branches servem para trabalhar em paralelo, mas, em algum momento, o trabalho precisa voltar para a linha principal. Uma proposta feita na branch `docs`, depois de pronta e revisada, precisa chegar à `main`. Juntar o trabalho de uma branch em outra se chama **integrar**, ou fazer um **merge** ("mesclar"). Nesta aula você vai fazer o tipo mais simples de integração, o **avanço rápido** (*fast-forward*).

## Quem recebe e quem é recebido

Num merge, há sempre dois papéis:

- a branch que **recebe** o trabalho: aquela em que você está;
- a branch que **traz** o trabalho: a que você indica no comando.

Por isso, a integração começa **trocando para a branch que vai receber**. Para levar o trabalho de `docs` para `main`:

```text
git switch main      ← vá para quem recebe
git merge docs       ← traga o trabalho de docs
```

Inverter a ordem é um erro comum: estando em `docs`, `git merge main` traria a `main` para dentro de `docs`, e não o contrário.

## O que falta integrar: `main..docs`

Antes de integrar, vale a pena ver o que vai chegar. A notação **`main..docs`** significa "commits que estão em `docs` mas **não** estão em `main`":

```text
git log --oneline main..docs
```

Se a lista vier vazia, não há nada novo em `docs` para integrar.

## Avanço rápido (fast-forward)

O caso mais simples acontece quando a `main` **não recebeu nenhum commit novo** desde que a `docs` foi criada. A `docs` está simplesmente "à frente" da `main`, na mesma linha:

```text
Antes:
[Cria a primeira instrução] ← [Descreve o editor]
          │                          │
         main                       docs

Depois de git merge docs (estando em main):
[Cria a primeira instrução] ← [Descreve o editor]
                                     │
                                main, docs
```

Em termos técnicos, o commit da `main` é um **ancestral** do commit da `docs`: ele aparece no caminho de pais que leva até a ponta da `docs`. Não há nada para combinar: o Git só **avança a etiqueta** da `main` até o commit da `docs`. Nenhum commit novo é criado. É por isso que esse caso se chama avanço rápido.

A opção **`--ff-only`** ("só avanço rápido") pede ao Git que integre **somente** se for possível avançar assim. Se as duas branches tiverem commits diferentes, ele recusa e não muda nada. Depois de algumas linhas de dica (`hint:`), a saída termina com:

```text
fatal: Not possible to fast-forward, aborting.
```

Isso é útil quando você quer ter certeza de que a integração vai ser simples. Quando as duas branches avançaram separadamente, é preciso um merge "de verdade", que pode ter conflitos, como você verá na próxima aula.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 11. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 11) && cd "$aula"
```

O cenário é o da aula anterior: a branch `docs` tem um commit a mais que a `main`, com o arquivo `editor.txt`. Você está na `main`, a branch que vai receber o trabalho. Confira com `git log --oneline --all --graph --decorate`:

```text
* 7d24a4e (docs) Descreve o editor
* 77f9c82 (HEAD -> main) Cria a primeira instrução
```

## E1 · Preveja e experimente

Preveja: depois do merge, o `editor.txt` vai existir na `main`? Um commit novo vai ser criado?

```bash
git branch --show-current
git log --oneline main..docs
git merge --ff-only docs
cat editor.txt
```

Saída esperada (os hashes serão outros):

```text
main
7d24a4e Descreve o editor
Updating 77f9c82..7d24a4e
Fast-forward
 editor.txt | 1 +
 1 file changed, 1 insertion(+)
 create mode 100644 editor.txt
Use um editor.
```

1. **`git branch --show-current`** confirma que você está na `main`, a branch que recebe.
2. **`git log --oneline main..docs`** mostra o que vai chegar: o commit `Descreve o editor`.
3. **`git merge --ff-only docs`** integra. A resposta diz `Updating 77f9c82..7d24a4e` ("atualizando de um commit para o outro") e `Fast-forward`: a `main` avançou até o commit da `docs`. Em seguida, resume os arquivos que mudaram.
4. **`cat editor.txt`** mostra que o arquivo agora existe na `main`.

Rode `git log --oneline --all --graph --decorate` de novo: as duas etiquetas, `main` e `docs`, apontam para o mesmo commit, e nenhum commit novo foi criado.

```text
* 7d24a4e (HEAD -> main, docs) Descreve o editor
* 77f9c82 Cria a primeira instrução
```

## E2 · Investigue uma variação

Repita a comparação `git log --oneline main..docs`. Explique a saída.

<details>
<summary>Ver solução comentada</summary>

A saída fica **vazia**. `main..docs` lista os commits de `docs` que faltam na `main`, e agora não falta nenhum: as duas apontam para o mesmo commit. Esse comando é uma boa forma de confirmar que uma integração foi concluída.

</details>

## E3 · Aplique em outra situação

Acrescente a instrução `Salve em UTF-8.` ao `editor.txt` na branch `docs` e faça uma segunda entrega na `main`, também por avanço rápido.

<details>
<summary>Ver uma pista</summary>

Troque para `docs`, edite e faça o commit. Depois, volte para a `main` (quem recebe) e rode o merge. O `git commit -am 'mensagem'` prepara e registra, de uma vez, todos os arquivos **já rastreados** que foram modificados.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git switch docs
echo 'Salve em UTF-8.' >> editor.txt
git commit -am 'Explica como salvar o texto'
git switch main
git merge --ff-only docs
cat editor.txt
```

```text
Switched to branch 'docs'
[docs 0415381] Explica como salvar o texto
 1 file changed, 1 insertion(+)
Switched to branch 'main'
Updating 7d24a4e..0415381
Fast-forward
 editor.txt | 1 +
 1 file changed, 1 insertion(+)
Use um editor.
Salve em UTF-8.
```

O `-a` do `git commit -am` faz o papel do `git add` para arquivos que o Git **já rastreia**, como o `editor.txt`. Ele não inclui arquivos novos, que continuam exigindo um `git add`. Depois do merge, o `editor.txt` da `main` tem as duas linhas.

</details>

## Resumo

- Integrar (fazer um **merge**) traz o trabalho de uma branch para outra.
- Comece na branch que **recebe**: `git switch main` e depois `git merge docs`.
- `git log --oneline main..docs` lista os commits de `docs` que ainda não estão em `main`.
- No **avanço rápido** (*fast-forward*), a branch que recebe só avança a etiqueta; nenhum commit novo é criado.
- `git merge --ff-only` integra só se der para avançar assim; senão, recusa sem mudar nada.
- `git commit -am 'mensagem'` prepara e registra os arquivos já rastreados que foram modificados.

[Preparação e fontes oficiais](#/git/referencia)
