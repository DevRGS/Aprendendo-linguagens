# Reproduzir a partir de clone limpo

Existe um problema clássico em entregas: "na minha máquina funciona". O autor testou tudo no próprio computador, mas esqueceu de registrar um arquivo, ou de enviar um commit, ou de publicar a tag. Na máquina dele, tudo parece certo, porque os arquivos estão lá. Na máquina de quem recebe, falta alguma coisa.

A forma mais confiável de evitar isso é conferir a entrega **como outra pessoa faria**: começando do zero, com um **clone limpo**, feito só a partir do remoto e da tag combinada. Se a entrega funciona num clone limpo, ela funciona para qualquer pessoa. Nesta aula você vai fazer essa conferência e conhecer o projeto final da trilha.

## Clonando uma versão específica

O `git clone` baixa, por padrão, a branch principal. Com a opção **`--branch`**, você escolhe o que baixar, inclusive uma **tag**:

```text
git clone --branch v1.0 ../central.git ../avaliacao
```

Esse comando cria a pasta `avaliacao` com o projeto exatamente como estava na versão `v1.0`, independentemente de a `main` ter avançado depois.

### HEAD destacado (*detached HEAD*)

Ao clonar uma tag, o Git mostra um aviso longo sobre o estado de **HEAD destacado** (*detached HEAD*). Ele significa: "o HEAD aponta direto para um commit, e não para uma branch". Isso acontece porque uma tag não é uma linha de trabalho: ela não avança. Para **conferir** uma versão, esse estado é perfeito. Se você quisesse **trabalhar** a partir dela, o próprio aviso sugere criar uma branch com `git switch -c nome`.

O aviso não é um erro. O `git status` desse clone mostra `Not currently on any branch` ("não está em nenhuma branch no momento").

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 20. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 20) && cd "$aula"
```

O cenário já tem a tag `v1.0` publicada no remoto, marcando o guia corrigido. Você vai fazer o papel de **avaliador**: alguém que só recebeu o endereço do remoto e o nome da tag. Para o desafio final, abra também o arquivo `projeto/README.md`, na pasta do kit. Ele traz o guia inicial, a observação de revisão, a solução e uma variação para praticar.

## E1 · Preveja e experimente

Preveja: o clone do avaliador vai começar com alguma mudança pendente? Ele vai estar em qual commit?

```bash
git clone --branch v1.0 ../central.git ../avaliacao
git -C ../avaliacao status --short
cat ../avaliacao/README.md
git -C ../avaliacao rev-parse HEAD
```

Saída esperada (o hash será outro; o aviso de HEAD destacado aparece logo depois de `done.`):

```text
Cloning into '../avaliacao'...
done.
Note: switching to '729a55c400a523093479642fa98d99da6a1ea305'.

You are in 'detached HEAD' state. You can look around, make experimental
changes and commit them, and you can discard any commits you make in this
state without impacting any branches by switching back to a branch.
...
Abra o guia.
729a55c400a523093479642fa98d99da6a1ea305
```

1. **`git clone --branch v1.0 ...`** cria o clone do avaliador na versão marcada. O aviso diz que o HEAD foi para o commit da tag, em estado destacado.
2. **`git -C ../avaliacao status --short`** não mostra nada: o clone começa **limpo**, só com o que veio do remoto.
3. **`cat ../avaliacao/README.md`** mostra o guia entregue: `Abra o guia.`.
4. **`git -C ../avaliacao rev-parse HEAD`** mostra o hash do commit em que o clone está. Compare com `git rev-parse 'v1.0^{commit}'`, rodado em `aluna`: os dois são iguais. O avaliador recebeu exatamente a versão marcada.

## E2 · Investigue uma variação

Acrescente uma instrução em `aluna`, **sem registrá-la**, com `echo 'Só local.' >> README.md`. O avaliador recebe essa linha?

<details>
<summary>Ver solução comentada</summary>

```bash
echo 'Só local.' >> README.md
cat ../avaliacao/README.md
```

```text
Abra o guia.
```

O guia do avaliador continua igual. A linha nova existe só no disco da `aluna`: ela não foi registrada, nem enviada, nem faz parte da tag. Esse é exatamente o "na minha máquina funciona": o autor vê a linha, o avaliador não. Por isso a conferência precisa ser feita num clone limpo.

</details>

## E3 · Aplique em outra situação

Agora é a sua vez de fazer uma entrega completa: o **projeto final** da trilha. Siga o roteiro do arquivo `projeto/README.md`, no kit. Você vai entregar as instruções de clone, o nome da tag, a resposta à revisão, a comparação do conteúdo antes e depois de preparar um arquivo (`git diff` × `git diff --cached`) e as provas de que o conteúdo está certo. No fim, explique, com as suas palavras, por que editar, preparar, registrar e publicar são ações diferentes.

<details>
<summary>Ver uma pista</summary>

O roteiro começa com `aula=$(bash preparar.sh 13)` e passa por todas as etapas da trilha: commit, branch de proposta, push, revisão, integração e tag. Três cuidados:

- **Envie cada commit novo da branch de proposta.** Depois do commit que responde à revisão, rode `git push origin guia` de novo, **antes** de integrar. O verificador confere a branch `guia` publicada no remoto, e não a do seu clone.
- **Publique a `main` e a tag**, com `git push origin main` e `git push origin guia-v1`.
- **Saiba ler o resultado.** Ao terminar, rode `bash "$kit/projeto/verificar.sh" ../central.git`. Ele faz um clone limpo, por isso o aviso de HEAD destacado aparece e é esperado. A entrega está certa **somente** se aparecer `Entrega conferida no clone limpo.`. Se o verificador terminar sem essa frase, algo ficou faltando: rode `echo $?` e, se o código for diferente de `0`, revise os passos, principalmente o envio da branch `guia`.

</details>

<details>
<summary>Ver solução comentada</summary>

A solução completa está no kit: leia e execute `bash projeto/solucao.sh`, a partir da pasta do kit. Ela cria um laboratório novo, faz todas as etapas e roda o verificador. Compare com o que você fez.

Sobre a pergunta final, uma resposta possível:

- **Editar** muda o arquivo só no disco do seu computador.
- **Preparar** (`git add`) escolhe o que vai entrar no próximo registro.
- **Registrar** (`git commit`) grava uma versão no histórico do seu clone.
- **Publicar** (`git push`) envia essa versão ao remoto, onde o time e o avaliador conseguem recebê-la.

Uma mudança só chega a outra pessoa depois de passar pelas quatro etapas. A conferência num clone limpo prova que isso aconteceu.

</details>

## Resumo

- Confira entregas num **clone limpo**, feito só a partir do remoto e da tag combinada. Se funciona ali, funciona para qualquer pessoa.
- `git clone --branch v1.0 endereço pasta` clona o projeto na versão marcada pela tag.
- Clonar uma tag deixa o clone em **HEAD destacado**: o HEAD aponta para um commit, e não para uma branch. Para conferir, está ótimo; para trabalhar, crie uma branch.
- Arquivos que ficaram só no disco do autor não aparecem no clone limpo.
- Editar, preparar, registrar e publicar são etapas diferentes. Uma mudança só chega aos outros depois de todas.

[Preparação e fontes oficiais](#/git/referencia)
