# Clonar o remoto de estudo

Até aqui, o repositório existia só no seu computador. Para trabalhar com outras pessoas, todas precisam ter acesso ao mesmo histórico. Isso acontece por meio de um **remoto**: uma cópia do repositório guardada em outro lugar, geralmente num serviço como o GitHub, de onde todos baixam as novidades e para onde todos enviam o próprio trabalho. Neste módulo, você vai aprender a colaborar por meio de um remoto. Nesta aula, o primeiro passo: **clonar** um repositório.

## Remotos e clones

- Um **remoto** é outro repositório, com o qual o seu troca commits. Na prática, ele costuma estar num servidor: uma URL como `https://github.com/usuario/projeto.git`.
- **Clonar** é baixar uma cópia **completa** de um remoto: todos os arquivos **e todo o histórico**, com todos os commits. O comando é `git clone endereço pasta`.

Cada clone é um repositório independente, com os seus próprios arquivos, índice e commits. Editar o seu clone não muda o remoto nem o clone das outras pessoas, até que alguém envie ou busque commits de propósito, como você vai ver nas próximas aulas.

```text
                    ┌──────────────────────┐
                    │  remoto (GitHub)     │
                    │  o ponto de encontro │
                    └──────────────────────┘
                      ▲    │          │    ▲
            git push  │    │ git clone│    │ git push
                      │    ▼ git fetch▼    │
            ┌────────────────┐      ┌────────────────┐
            │ seu computador │      │ computador da  │
            │ (um clone)     │      │ colega (outro  │
            │                │      │ clone)         │
            └────────────────┘      └────────────────┘
```

### O apelido `origin`

Ao clonar, o Git guarda o endereço do remoto com um apelido: **`origin`** ("origem"). Assim, em vez de digitar a URL toda vez, você escreve só `origin`. O comando `git remote -v` mostra os remotos configurados e seus endereços.

## O laboratório imita um time

Para você praticar colaboração sem precisar de internet nem de conta, o laboratório deste módulo simula um time usando pastas no seu computador:

| No laboratório | No mundo real |
|---|---|
| `central.git` | o repositório no GitHub, o ponto de encontro |
| `aluna` | o seu computador, com o seu clone |
| `colega` | o computador de outra pessoa do time, com outro clone |

A pasta `central.git` é um repositório especial, sem diretório de trabalho (chamado de repositório *bare*): ela só guarda o histórico, como um servidor. Você nunca edita arquivos dentro dela; só troca commits com ela. Tudo o que você fizer aqui funciona igual com um remoto do GitHub; só o endereço muda.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 13. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 13) && cd "$aula"
```

Você está em `aluna`. Confira as pastas vizinhas com `ls ..` e o remoto configurado com `git remote -v`:

```text
aluna  central.git  colega
```

```text
origin	../central.git (fetch)
origin	../central.git (push)
```

O seu repositório tem um remoto chamado `origin`, que aponta para `../central.git`. As duas linhas mostram o endereço usado para **buscar** (*fetch*) e para **enviar** (*push*); normalmente, são iguais. Nesta aula, você vai criar uma **terceira** cópia, chamada `leitura`, clonando o remoto central.

## E1 · Preveja e experimente

Preveja: o clone novo vai ter o `README.md` com o texto `Abra o guia.`? Qual apelido ele vai dar ao remoto?

```bash
git clone ../central.git ../leitura
git -C ../leitura remote -v
git -C ../leitura show HEAD:README.md
```

Saída esperada (o começo do endereço muda na sua máquina):

```text
Cloning into '../leitura'...
done.
origin	/tmp/tmp.Xy12AbC/aluna/../central.git (fetch)
origin	/tmp/tmp.Xy12AbC/aluna/../central.git (push)
Abra o guia.
```

1. **`git clone ../central.git ../leitura`** cria a pasta `leitura`, ao lado de `aluna`, com uma cópia completa do repositório central: "clonando em '../leitura'... pronto".
2. **`git -C ../leitura remote -v`** mostra o remoto do clone novo. O `-C pasta` faz o Git agir **como se você estivesse naquela pasta**, sem precisar entrar nela com `cd`. O clone chamou o remoto de `origin`, automaticamente.
3. **`git -C ../leitura show HEAD:README.md`** mostra o `README.md` no último commit do clone: `Abra o guia.`, o mesmo histórico do remoto.

## E2 · Investigue uma variação

Faça uma edição no clone `leitura`, com `echo 'Somente leitura local.' >> ../leitura/README.md`. O clone da `aluna` também muda? Confira o status dos dois.

<details>
<summary>Ver solução comentada</summary>

```bash
echo 'Somente leitura local.' >> ../leitura/README.md
git status --short
git -C ../leitura status --short
```

```text
 M README.md
```

O primeiro `git status --short`, rodado em `aluna`, não mostra nada: a sua pasta continua limpa. O segundo, rodado em `leitura`, mostra o `README.md` modificado. Cada clone é independente: uma edição num clone não aparece nos outros, nem no remoto.

</details>

## E3 · Aplique em outra situação

Descubra para qual commit a branch `main` do remoto aponta, **sem** abrir os arquivos internos de `central.git`.

<details>
<summary>Ver uma pista</summary>

`git ls-remote origin` pergunta ao remoto quais branches e tags ele tem. Você pode filtrar só a `main` com `refs/heads/main`.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git ls-remote origin refs/heads/main
```

```text
4c54b7f52fb11cd9f07d4905a7b9ce9f040a6b37	refs/heads/main
```

A linha mostra o hash do commit e o nome completo da branch no remoto: `refs/heads/main`, que é como o Git chama internamente a branch `main`. Se você rodar `git rev-parse HEAD`, vai ver o mesmo hash: o seu clone e o remoto estão no mesmo commit. O hash da sua máquina será outro.

</details>

## Resumo

- Um **remoto** é outra cópia do repositório, normalmente num servidor como o GitHub, usada como ponto de encontro do time.
- `git clone endereço pasta` baixa uma cópia completa: arquivos e todo o histórico.
- O remoto de um clone recebe o apelido **`origin`**. `git remote -v` mostra os remotos e seus endereços.
- Cada clone é independente: edições num clone não aparecem nos outros.
- `git -C pasta comando` executa um comando Git em outra pasta, sem precisar de `cd`.
- `git ls-remote origin` pergunta ao remoto quais branches ele tem e para quais commits elas apontam.

[Preparação e fontes oficiais](#/git/referencia)
