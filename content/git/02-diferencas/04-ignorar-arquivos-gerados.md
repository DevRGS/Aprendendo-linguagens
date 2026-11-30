# Ignorar arquivos gerados

Nem todo arquivo da pasta do projeto deve entrar no histórico. Alguns são **gerados automaticamente** por programas e podem ser recriados a qualquer momento:

- **logs**, os registros de execução de um programa (`execucao.log`);
- **resultados de compilação**, como os `.class` do Java;
- **dependências baixadas**, como a pasta `node_modules` de projetos JavaScript;
- arquivos do sistema e do editor, como `.DS_Store`, no macOS, ou a pasta `.vscode`.

Outros **não podem** entrar de jeito nenhum: arquivos com **senhas, chaves de acesso e dados pessoais**. Um repositório compartilhado pode ser lido por muitas pessoas.

Se esses arquivos ficarem soltos na pasta, o `git status` passa a listá-los o tempo todo, e é fácil incluí-los por engano num `git add .`. Nesta aula você vai usar o arquivo **`.gitignore`** para dizer ao Git quais arquivos ele deve ignorar.

## O arquivo `.gitignore`

O `.gitignore` é um arquivo de texto comum, que fica na raiz do repositório. Cada linha é um **padrão** que descreve arquivos a ignorar:

```text
# Linhas começadas com # são comentários.
# Qualquer arquivo terminado em .log:
*.log
# A pasta node_modules inteira (a barra no fim indica uma pasta):
node_modules/
# Um arquivo específico:
.env
# Todos os arquivos compilados do Java:
*.class
```

O `*` significa "qualquer sequência de caracteres". Assim, `*.log` alcança `execucao.log`, `erros.log` e qualquer outro nome terminado em `.log`.

O próprio `.gitignore` **deve** entrar no histórico, com `git add .gitignore`. Assim, todas as pessoas que trabalham no projeto recebem as mesmas regras.

## O que o `.gitignore` não faz

O `.gitignore` só afeta arquivos **não rastreados**, isto é, que o Git ainda não registrou. Ele impede que eles apareçam no `git status` como novos e que entrem num `git add .`. Mas, se um arquivo **já** foi registrado num commit, acrescentá-lo ao `.gitignore` não muda nada: o Git continua acompanhando as mudanças dele.

> [!CAUTION]
> Se uma senha já entrou num commit, colocar o arquivo no `.gitignore` **não** a remove do histórico: qualquer pessoa com acesso ao repositório ainda consegue ver a versão antiga. Nesse caso, troque a senha imediatamente. Para parar de acompanhar um arquivo já registrado, mantendo-o no disco, use `git rm --cached arquivo` e faça um commit; o histórico antigo continua existindo.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 8. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 8) && cd "$aula"
```

O `README.md` já faz parte do primeiro commit. Você vai criar um arquivo que simula a saída de uma ferramenta, um log, e impedir que ele polua o status.

## E1 · Preveja e experimente

Preveja: depois de criar a regra, o `execucao.log` ainda vai aparecer no status? E o `.gitignore`?

```bash
echo 'resultado local' > execucao.log
echo '*.log' > .gitignore
git status --short
git check-ignore -v execucao.log
```

Saída esperada:

```text
?? .gitignore
.gitignore:1:*.log	execucao.log
```

1. `echo 'resultado local' > execucao.log` cria o log. Se você rodasse `git status --short` neste ponto, veria `?? execucao.log`.
2. `echo '*.log' > .gitignore` cria o `.gitignore` com a regra `*.log`. As **aspas** são importantes: sem elas, o próprio Bash trocaria `*.log` pelos nomes dos arquivos `.log` da pasta (aqui, `execucao.log`) antes de executar o comando, e a regra gravada seria só esse nome. Entre aspas, o padrão chega ao arquivo exatamente como foi escrito.
3. **`git status --short`** agora mostra só o `.gitignore`, como arquivo novo (`??`). O `execucao.log` **sumiu** da lista: ele continua na pasta (confira com `ls`), mas o Git passou a ignorá-lo.
4. **`git check-ignore -v execucao.log`** explica **por que** o arquivo é ignorado: a regra está no arquivo `.gitignore`, linha `1`, padrão `*.log`. Esse comando é útil quando você não entende por que um arquivo some, ou não some, do status.

## E2 · Investigue uma variação

Acrescente `README.md` às regras do `.gitignore` com `echo README.md >> .gitignore`, edite o `README.md` com `echo 'Teste' >> README.md` e consulte o status. A edição do `README.md` some?

<details>
<summary>Ver solução comentada</summary>

```bash
echo README.md >> .gitignore
echo 'Teste' >> README.md
git status --short
```

```text
 M README.md
?? .gitignore
```

A edição **continua visível**. O `README.md` já estava rastreado desde o primeiro commit, e o `.gitignore` só vale para arquivos não rastreados. É por isso que não dá para "esconder" mudanças de um arquivo que já faz parte do projeto colocando-o no `.gitignore`.

</details>

## E3 · Aplique em outra situação

Refaça o `.gitignore` para ignorar **só** os logs, inclua-o no próximo commit e preveja: alguém que baixar este repositório em outro computador vai receber o `execucao.log`? E a regra?

<details>
<summary>Ver solução comentada</summary>

```bash
echo '*.log' > .gitignore
git add .gitignore
git commit -m 'Ignora logs locais'
```

```text
[main 1f54170] Ignora logs locais
 1 file changed, 1 insertion(+)
 create mode 100644 .gitignore
```

O `>` substituiu o conteúdo, e o `.gitignore` voltou a ter só `*.log`. A **regra** entra no histórico e vai junto com o projeto para qualquer outro computador. O **log**, por sua vez, nunca foi registrado: ele fica só nesta máquina. A edição `Teste` do `README.md`, feita no E2, continua no disco, sem preparar; se quiser descartá-la, use `git restore README.md`.

</details>

## Resumo

- Arquivos gerados (logs, compilados, dependências) e arquivos com segredos não devem entrar no histórico.
- O `.gitignore`, na raiz do repositório, lista padrões de arquivos a ignorar: `*.log`, `pasta/`, `.env`.
- O `.gitignore` deve ser registrado num commit, para que todos usem as mesmas regras.
- Ele só afeta arquivos **não rastreados**. Arquivos já registrados continuam acompanhados.
- `git check-ignore -v arquivo` mostra qual regra ignora um arquivo.
- Uma senha que já entrou num commit continua no histórico: troque-a.

[Preparação e fontes oficiais](#/git/referencia)
