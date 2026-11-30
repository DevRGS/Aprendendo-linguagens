# Enviar uma branch

Na aula anterior, você trouxe o trabalho de outra pessoa para o seu clone. Agora vai fazer o caminho contrário: **enviar** os seus commits para o remoto, para que o time possa vê-los. O comando é **`git push`** ("empurrar").

Uma boa prática em times é não enviar mudanças direto para a `main`. Em vez disso, você cria uma **branch de proposta**, faz os commits nela e envia essa branch. Assim, a `main` publicada continua intacta enquanto as outras pessoas revisam a proposta. Na próxima aula, você vai abrir um *pull request* justamente a partir de uma branch enviada.

## `git push`

```text
git push origin glossario
          │        │
       remoto    branch que você quer enviar
```

O `git push` envia ao remoto os commits da branch que ele ainda não tem e faz a branch de mesmo nome, lá no remoto, apontar para o seu último commit. Se a branch ainda não existir no remoto, ela é criada.

### O `-u` no primeiro envio

No **primeiro** envio de uma branch, use a opção **`-u`** (de *upstream*):

```text
git push -u origin glossario
```

Ela liga a sua branch `glossario` à branch `origin/glossario` do remoto. Essa ligação se chama **acompanhamento** (*tracking*). A partir daí:

- `git push` e `git pull`, sem mais nada, já sabem para onde enviar e de onde buscar;
- o `git status` passa a dizer se a sua branch está à frente ou atrás da branch do remoto.

Você só precisa do `-u` uma vez por branch.

## Quando o remoto recusa o envio

Se alguém enviou commits para a mesma branch e você ainda não os integrou à sua, o remoto **recusa** o seu envio, para não apagar o trabalho dessa pessoa. Se você ainda não tinha buscado as novidades, a mensagem é esta:

```text
To ../central.git
 ! [rejected]        main -> main (fetch first)
error: failed to push some refs to '../central.git'
hint: Updates were rejected because the remote contains work that you do not
hint: have locally. This is usually caused by another repository pushing to
hint: the same ref. If you want to integrate the remote changes, use
hint: 'git pull' before pushing again.
hint: See the 'Note about fast-forwards' in 'git push --help' for details.
```

"Envio rejeitado (busque primeiro); o remoto tem trabalho que você não tem localmente." Se você já tinha buscado, mas não integrou, a recusa é a mesma, com outra explicação: `! [rejected] main -> main (non-fast-forward)` e `the tip of your current branch is behind its remote counterpart` ("a ponta da sua branch está atrás da branch do remoto").

Nesse momento, a sua branch e a do remoto **divergiram**: cada uma tem um commit que a outra não tem, como na aula de conflitos. Por isso, o `git merge --ff-only` da aula anterior não serve: ele recusa quando as duas avançaram. A solução é buscar, fazer um merge de verdade e enviar de novo:

```text
git fetch origin
git merge --no-edit origin/main
git push origin main
```

- `git fetch origin` traz os commits da outra pessoa.
- `git merge --no-edit origin/main` junta esse trabalho ao seu, criando um commit de merge com a mensagem padrão (`Merge remote-tracking branch 'origin/main'`). O `--no-edit` evita que o editor abra para você escrever a mensagem. Se as duas pessoas tiverem mudado o mesmo trecho, aparece um conflito, que você resolve como na aula 12.
- `git push origin main` envia de novo. Agora a sua branch contém o trabalho do remoto, e o envio é aceito.

> [!NOTE]
> A dica da mensagem sugere `git pull`. Quando as branches divergiram, o `git pull` sem configuração pode parar com `fatal: Need to specify how to reconcile divergent branches.`, pedindo que você escolha entre juntar com merge ou reorganizar os commits (*rebase*). Para fazer o mesmo que os comandos acima de uma vez, use `git pull --no-rebase --no-edit`.

> [!CAUTION]
> Na internet, você vai ver a sugestão de usar `git push --force` para "resolver" essa recusa. Não use numa branch compartilhada: o `--force` **substitui** o histórico do remoto pelo seu e apaga os commits das outras pessoas.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 15. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 15) && cd "$aula"
```

O cenário é o time simulado da aula 13: você em `aluna`, o remoto `central.git` e o clone `colega`. Você vai criar uma branch de proposta, `glossario`, com um arquivo próprio, e enviá-la ao remoto `origin`.

## E1 · Preveja e experimente

Preveja: depois do envio, o remoto vai ter uma branch nova? A `main` do remoto vai mudar?

```bash
git switch -c glossario
echo 'Clone: cópia com histórico.' > termos.txt
git add termos.txt
git commit -m 'Define clone no glossário'
git push -u origin glossario
```

Saída esperada (os hashes serão outros):

```text
Switched to a new branch 'glossario'
[glossario cc427e4] Define clone no glossário
 1 file changed, 1 insertion(+)
 create mode 100644 termos.txt
To ../central.git
 * [new branch]      glossario -> glossario
branch 'glossario' set up to track 'origin/glossario'.
```

1. As quatro primeiras linhas criam a branch, o arquivo e o commit, como no módulo 3.
2. **`git push -u origin glossario`** envia a branch. A resposta mostra o destino (`To ../central.git`) e `* [new branch] glossario -> glossario`: uma branch nova foi criada no remoto. A última linha confirma o `-u`: a branch local passou a acompanhar `origin/glossario`.

Rode `git status` e veja o acompanhamento em ação:

```text
On branch glossario
Your branch is up to date with 'origin/glossario'.
```

Para ver o acompanhamento de todas as branches de uma vez, use `git branch -vv`. Ele lista cada branch local com o último commit e, entre colchetes, a branch do remoto que ela acompanha (os hashes serão outros):

```text
* glossario cc427e4 [origin/glossario] Define clone no glossário
  main      d56c687 [origin/main] Cria a primeira instrução
```

A `main` do remoto não mudou: você enviou só a branch `glossario`. Confira com `git ls-remote origin`, que agora lista as duas branches do remoto.

## E2 · Investigue uma variação

Confirme que a proposta chegou ao remoto olhando a partir do **outro colaborador**, o clone `colega`.

<details>
<summary>Ver uma pista</summary>

O clone `colega` precisa primeiro buscar as novidades (`git -C ../colega fetch origin`). Depois, ele pode ler o arquivo da branch do remoto com `git -C ../colega show origin/glossario:termos.txt`.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git -C ../colega fetch origin
git -C ../colega show origin/glossario:termos.txt
```

```text
From /tmp/tmp.Xy12AbC/aluna/../central
 * [new branch]      glossario  -> origin/glossario
Clone: cópia com histórico.
```

O fetch da colega encontrou a branch nova (`[new branch] glossario -> origin/glossario`), e ela consegue ler a sua definição. É assim que o time vê uma proposta: buscando do remoto.

</details>

## E3 · Aplique em outra situação

Comprove que a `main` publicada no remoto continua **sem** o `termos.txt`, enquanto a branch `glossario` publicada tem esse arquivo.

<details>
<summary>Ver solução comentada</summary>

```bash
git ls-tree --name-only origin/main
git ls-tree --name-only origin/glossario
```

```text
README.md
README.md
termos.txt
```

A `origin/main` lista só o `README.md`; a `origin/glossario` lista também o `termos.txt`. A proposta foi publicada sem tocar na branch principal. Ela só vai chegar à `main` quando alguém integrá-la, normalmente depois de uma revisão.

</details>

## Resumo

- `git push origin branch` envia os commits da branch ao remoto e cria a branch lá, se necessário.
- No primeiro envio, `git push -u origin branch` liga a branch local à do remoto. Depois disso, basta `git push`.
- Envie as propostas em branches próprias, para que a `main` publicada fique intacta durante a revisão.
- Se o remoto tiver commits que você não integrou, o envio é recusado (`fetch first` ou `non-fast-forward`): rode `git fetch origin`, `git merge --no-edit origin/main` e envie de novo.
- Não use `git push --force` em branches compartilhadas.

[Preparação e fontes oficiais](#/git/referencia)
