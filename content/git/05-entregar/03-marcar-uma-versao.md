# Marcar uma versão

O guia foi corrigido, conferido e publicado. Agora você quer dizer ao time: "esta é a **versão 1.0**, a que deve ser usada". O problema é que a `main` continua andando: amanhã ela vai ter commits novos, e "a versão que estava na `main` na segunda-feira" é uma referência fácil de perder. Nesta aula você vai dar um **nome permanente** a uma versão, com uma **tag**.

## Tag: uma etiqueta que não se move

Uma **tag** ("etiqueta") é um nome fixo para um commit. Ela parece uma branch, mas com uma diferença fundamental:

| | Branch | Tag |
|---|---|---|
| Aponta para | um commit | um commit |
| Avança com novos commits? | **sim**: acompanha o trabalho | **não**: fica para sempre no mesmo commit |
| Uso típico | linha de trabalho (`main`, `docs`) | versão entregue (`v1.0`, `v2.3.1`) |

```text
[...] ← [Revert "Indica arquivo..."] ← [Inicia edição seguinte]
                  │                              │
               v1.0 (tag: fica aqui)          main (branch: segue em frente)
```

Por isso, tags são usadas para marcar **versões entregues** de um programa ou documento. Qualquer pessoa, a qualquer momento, consegue recuperar exatamente o que foi entregue como `v1.0`. No GitHub, as tags aparecem na página do repositório e servem de base para as **Releases**, as páginas de lançamento de versões.

Os nomes de versão costumam seguir o padrão `v` + números: `v1.0`, `v1.1`, `v2.0`. Mudar o primeiro número indica uma mudança grande; mudar o último, uma correção pequena.

### Tags anotadas

Existem dois tipos de tag. A **anotada**, criada com `git tag -a`, guarda também quem criou a marca, quando e uma mensagem, como um commit. É a recomendada para versões entregues:

```text
git tag -a v1.0 -m 'Guia revisado'
```

Sem o `-a`, o Git cria uma tag "leve", que é só o nome apontando para o commit, sem autor nem mensagem.

### Tags precisam ser enviadas

O `git push` comum envia branches, mas **não** envia tags. Para publicar uma tag, envie-a pelo nome:

```text
git push origin v1.0
```

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 19. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 19) && cd "$aula"
```

A `main` já contém o guia corrigido, com a reversão publicada no remoto. Antes de marcar uma versão, confira sempre o que está sendo marcado.

## E1 · Preveja e experimente

```bash
git show HEAD:README.md
git tag -a v1.0 -m 'Guia revisado'
git push origin v1.0
git ls-remote --tags origin
```

Saída esperada (os hashes serão outros):

```text
Abra o guia.
To ../central.git
 * [new tag]         v1.0 -> v1.0
252bfd8c745a7015c87ed486245179efca85d441	refs/tags/v1.0
729a55c400a523093479642fa98d99da6a1ea305	refs/tags/v1.0^{}
```

1. **`git show HEAD:README.md`** confere o conteúdo que vai ser marcado: o guia corrigido.
2. **`git tag -a v1.0 -m 'Guia revisado'`** cria a tag anotada `v1.0` no commit atual. Não mostra nada quando dá certo.
3. **`git push origin v1.0`** publica a tag: `* [new tag] v1.0 -> v1.0`.
4. **`git ls-remote --tags origin`** pergunta ao remoto quais tags ele tem. Aparecem duas linhas para a mesma tag: a primeira é o objeto da tag anotada (com autor, data e mensagem); a segunda, terminada em `^{}`, é o **commit** para onde a tag aponta.

Para ver os detalhes da tag, use `git show v1.0`: aparecem o autor da marca (`Tagger`), a data, a mensagem `Guia revisado` e, em seguida, o commit marcado. Para listar as tags do seu clone, use `git tag`.

## E2 · Investigue uma variação

Compare o hash do commit marcado pela tag com o hash do commit da `main`. Eles são iguais agora?

<details>
<summary>Ver uma pista</summary>

`git rev-parse nome` mostra o hash completo de um commit. Para a tag anotada, use `'v1.0^{commit}'`, que pede o commit para onde ela aponta, e não o objeto da tag.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git rev-parse 'v1.0^{commit}'
git rev-parse main
```

```text
729a55c400a523093479642fa98d99da6a1ea305
729a55c400a523093479642fa98d99da6a1ea305
```

Os dois hashes são iguais: neste momento, a tag e a branch apontam para o mesmo commit. As aspas são uma precaução: garantem que o Bash passe `^{commit}` ao Git exatamente como foi escrito.

</details>

## E3 · Aplique em outra situação

Faça um commit **depois** da entrega e confirme que a tag continua identificando a versão original.

<details>
<summary>Ver solução comentada</summary>

```bash
echo 'Próxima edição.' >> README.md
git commit -am 'Inicia edição seguinte'
git show v1.0:README.md
git log --oneline --decorate -3
```

```text
[main 9a3cdb1] Inicia edição seguinte
 1 file changed, 1 insertion(+)
Abra o guia.
9a3cdb1 (HEAD -> main) Inicia edição seguinte
729a55c (tag: v1.0, origin/main) Revert "Indica arquivo que ainda não existe"
afeec40 Indica arquivo que ainda não existe
```

A `main` avançou para o commit novo, mas a tag `v1.0` ficou no commit entregue: `git show v1.0:README.md` mostra o guia sem a linha `Próxima edição.`. O `git log --decorate` mostra a etiqueta `tag: v1.0` parada no commit anterior. É exatamente para isso que as tags servem.

</details>

## Resumo

- Uma **tag** é um nome fixo para um commit. Diferente de uma branch, ela não avança com novos commits.
- Use tags para marcar versões entregues, como `v1.0`.
- `git tag -a nome -m 'mensagem'` cria uma tag **anotada**, com autor, data e mensagem.
- Tags não são enviadas pelo `git push` comum: use `git push origin nome-da-tag`.
- `git tag` lista as tags; `git show v1.0` mostra os detalhes; `git ls-remote --tags origin` lista as tags do remoto.
- `git show v1.0:arquivo` recupera o arquivo exatamente como estava na versão marcada.

[Preparação e fontes oficiais](#/git/referencia)
