# Identificar o repositório

Se você já salvou arquivos como `trabalho.docx`, `trabalho_final.docx` e `trabalho_final_AGORA_VAI.docx`, já sentiu o problema que o Git resolve. Depois de algumas semanas, ninguém lembra o que mudou entre uma versão e outra, qual é a mais recente, nem como voltar a uma versão antiga sem perder o que veio depois. Com duas ou três pessoas editando os mesmos arquivos, fica ainda pior.

Nesta aula você vai entender o que são **controle de versão**, **Git** e **GitHub**, instalar o Git, conhecer o laboratório desta trilha e criar seu primeiro **repositório**.

## O que é controle de versão

Um **sistema de controle de versão** guarda o histórico de um projeto. Em vez de manter várias cópias da pasta, você trabalha numa pasta só e, de tempos em tempos, pede ao sistema que registre um "momento" do projeto, com uma mensagem que explica o que mudou. Cada registro guarda:

- o conteúdo dos arquivos naquele momento;
- quem fez a mudança e quando;
- uma mensagem explicando o motivo.

Com isso, você pode ver tudo o que aconteceu, comparar dois momentos, voltar a uma versão antiga e trabalhar em paralelo com outras pessoas sem que uma apague o trabalho da outra.

Pense num jogo com "pontos de salvamento". Você salva antes de uma parte difícil; se der errado, volta ao último ponto. No Git, cada ponto de salvamento se chama **commit**, e você vai criar o primeiro na aula 4.

## Git e GitHub não são a mesma coisa

Os dois nomes aparecem juntos o tempo todo, mas são coisas diferentes:

| | Git | GitHub |
|---|---|---|
| O que é | um **programa** que você instala no computador | um **site** (um serviço na internet) |
| Para que serve | registrar e consultar o histórico do projeto | guardar uma cópia do projeto na internet e colaborar com outras pessoas |
| Precisa de internet? | não | sim |
| Precisa de conta? | não | sim |

O Git funciona sozinho, no seu computador, sem conta e sem internet. O GitHub é um dos serviços que guardam cópias de projetos Git para que outras pessoas possam baixá-las, sugerir mudanças e revisar o trabalho. Existem outros serviços parecidos, como GitLab e Bitbucket. Nesta trilha, os módulos 1 a 3 usam só o Git; o GitHub aparece no módulo 4.

## O que é um repositório

Um **repositório** (ou "repo") é uma pasta de projeto cujo histórico é controlado pelo Git. Ele tem duas partes:

- O **diretório de trabalho**: os arquivos normais da pasta, que você abre e edita no editor, como sempre.
- A pasta **`.git`**: uma pasta escondida, dentro do projeto, onde o Git guarda o histórico e as configurações. Você não edita nada dentro dela; o Git cuida disso.

```text
meu-projeto/          ← o repositório
├── .git/             ← o histórico (administrado pelo Git; não mexa)
├── README.md         ← diretório de trabalho: os arquivos que você edita
└── textos/
    └── capitulo1.txt
```

Apagar a pasta `.git` apaga todo o histórico, mas mantém os arquivos atuais. Por isso, cuidado com ela.

## 1. Instale o Git

| Sistema | Como instalar |
|---|---|
| Windows | Baixe o **Git for Windows** em git-scm.com e execute o instalador. As opções padrão servem. Ele instala também o **Git Bash**, o terminal que você vai usar. |
| macOS | Abra o Terminal e digite `git --version`. Se o Git não estiver instalado, o sistema oferece instalar as "ferramentas de linha de comando"; aceite. |
| Linux (Ubuntu e derivados) | No terminal: `sudo apt update` e depois `sudo apt install git`. |

> [!TIP]
> No instalador do Windows, há uma tela para escolher o **editor padrão** do Git. Se você não conhece o Vim, escolha **Nano** ou **Visual Studio Code**. Esta trilha sempre informa a mensagem dos commits na própria linha de comando, então o editor raramente abre, mas é bom estar preparado. Veja o aviso sobre o Vim na aula 4.

## 2. Abra o Bash

Os comandos desta trilha são escritos para o **Bash**, um tipo de terminal: uma janela onde você digita comandos e o computador responde com texto.

- **Windows:** abra o menu Iniciar e procure **Git Bash**. Não use o Prompt de Comando nem o PowerShell nesta trilha: alguns comandos são diferentes neles.
- **Linux:** abra o Terminal. Ele já usa Bash.
- **macOS:** abra o Terminal e digite `bash`, depois Enter. O Terminal do macOS usa outro programa, o zsh, por padrão; digitar `bash` troca para o Bash naquela janela. Pode aparecer o aviso `The default interactive shell is now zsh`: é normal e pode ser ignorado.

> [!TIP]
> Para **colar** um comando copiado da aula no terminal: no Git Bash, use **Shift + Insert** ou clique com o botão direito e escolha **Paste**; no Terminal do Linux, **Ctrl + Shift + V**; no macOS, **Cmd + V**. No terminal, **Ctrl + C** não copia: ele **interrompe** o comando que está rodando.

Confira as versões:

```bash
git --version
bash --version
```

A primeira linha deve mostrar algo como `git version 2.47.3`. A trilha precisa do **Git 2.28 ou mais novo**. Os números depois podem variar.

Três comandos do terminal aparecem o tempo todo. Se quiser praticar mais o terminal, a trilha [Terminal Linux](#/linux) ensina tudo desde o começo.

| Comando | O que faz |
|---|---|
| `pwd` | mostra em que pasta você está |
| `ls` | lista os arquivos da pasta (`ls -a` mostra também os escondidos, que começam com `.`) |
| `cd pasta` | entra numa pasta (`cd ..` volta para a pasta de cima) |

## 3. Baixe o laboratório da trilha

Para você praticar sem medo de estragar nada, a trilha tem um **laboratório**: um pacote com um script que monta, para cada aula, uma pasta de treino descartável com os arquivos certos.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

1. Baixe o arquivo acima e extraia-o numa pasta sua, por exemplo `kit-git`. No Windows, clique com o botão direito no arquivo e escolha **Extrair tudo**; troque o nome da pasta de destino por `kit-git` para não confundir com a subpasta `projeto` que existe dentro do kit. No Linux e no macOS, abra o terminal na pasta onde o arquivo foi baixado (por exemplo, `cd ~/Downloads`) e rode `unzip projeto.zip -d kit-git`. No macOS, o Safari pode extrair o arquivo sozinho, criando uma pasta `projeto`; nesse caso, use essa pasta como o kit.
2. Abra o Bash **dentro da pasta extraída**, a que contém o arquivo `preparar.sh`. No Windows, abra essa pasta no Explorador de Arquivos, clique com o botão direito num espaço vazio e escolha **Open Git Bash here** (no Windows 11, ela fica em **Mostrar mais opções**). No Linux e no macOS, use `cd` até a pasta, por exemplo `cd ~/Downloads/kit-git`.
3. Confira com `ls`: a lista deve mostrar `preparar.sh`, `README.md` e `projeto`.
4. Guarde o endereço da pasta do kit numa variável, para voltar a ela facilmente depois:

```bash
kit=$PWD
```

5. Prepare o laboratório da aula 1:

```bash
aula=$(bash preparar.sh 1) && cd "$aula"
```

Essa linha faz três coisas:

- `bash preparar.sh 1` executa o script do kit, que cria uma pasta de treino nova para a aula **1** e mostra o endereço dela.
- `aula=$( ... )` guarda esse endereço numa variável chamada `aula`.
- `&& cd "$aula"` entra na pasta de treino, mas só se o passo anterior deu certo.

Rode `pwd`. O endereço termina em `/aluna`, algo como `/tmp/tmp.Xy12AbC/aluna` (no macOS, começa com `/var/folders/`). A parte do meio é sorteada e muda a cada preparação. Nesta aula, a pasta `aluna` começa **vazia**: você mesmo vai transformá-la num repositório.

> [!NOTE]
> Cada preparação cria uma pasta nova, numa área temporária do sistema. Para recomeçar uma aula do zero, volte ao kit com `cd "$kit"` e rode a preparação de novo. Se você fechou o Bash, a variável `kit` some: abra o Bash na pasta do kit outra vez e repita `kit=$PWD`.

## E1 · Preveja e experimente

Antes de rodar, tente prever: depois desses comandos, o que muda na pasta `aluna`?

```bash
git init -b main
git config --local user.name "Lia"
git config --local user.email "lia@example.invalid"
git rev-parse --show-toplevel
```

Saída esperada (o começo dos endereços muda na sua máquina; no Windows, aparece algo como `C:/Users/.../AppData/Local/Temp/...`, e no macOS, `/private/var/folders/...`):

```text
Initialized empty Git repository in /tmp/tmp.Xy12AbC/aluna/.git/
/tmp/tmp.Xy12AbC/aluna
```

Linha por linha:

1. **`git init -b main`** transforma a pasta atual num repositório: cria a pasta escondida `.git`. A mensagem diz "repositório Git vazio inicializado". A opção `-b main` dá o nome `main` à linha principal do projeto (a **branch** principal, assunto do módulo 3). Sem essa opção, versões do Git podem usar o nome antigo `master` e mostrar um aviso.
2. **`git config --local user.name "Lia"`** e **`user.email`** definem a **identidade**: o nome e o e-mail que ficam gravados em cada commit, como autoria. A opção `--local` grava essa configuração só neste repositório de treino. Esses comandos não mostram nada quando dão certo.
3. **`git rev-parse --show-toplevel`** mostra a **raiz** do repositório: a pasta que contém o `.git`.

Rode `ls -a` e você verá a pasta `.git`, que não aparece num `ls` comum. Rode `git status`:

```text
On branch main

No commits yet

nothing to commit (create/copy files and use "git add" to track)
```

O Git diz: "na branch main; ainda não há commits; nada para registrar". O repositório existe, mas o histórico está vazio.

> [!NOTE]
> As mensagens do Git aparecem em inglês. O Git não tem tradução para o português do Brasil, então, num computador em português, ele usa o inglês. As aulas traduzem as mensagens importantes.

> [!TIP]
> Nos seus projetos de verdade, configure a identidade **uma vez só**, para todos os repositórios, com `--global` no lugar de `--local`: `git config --global user.name "Seu Nome"` e `git config --global user.email "seu@email.com"`. Se for usar o GitHub, use o mesmo e-mail da sua conta. No laboratório, a trilha usa `--local` para não alterar a configuração do seu computador.

## E2 · Investigue uma variação

Crie uma subpasta com `mkdir textos`, entre nela com `cd textos` e rode `git rev-parse --show-toplevel` de novo. A raiz muda?

<details>
<summary>Ver solução comentada</summary>

A raiz continua terminando em `/aluna`. Quando você roda um comando Git numa subpasta, ele procura a pasta `.git` subindo pelos diretórios superiores até encontrá-la. Por isso, todos os comandos Git funcionam de qualquer subpasta do projeto e sempre se referem ao repositório inteiro.

</details>

## E3 · Aplique em outra situação

Ainda dentro de `textos`, confira qual nome de autoria ficará gravado nos commits deste repositório. Depois, volte para a raiz.

<details>
<summary>Ver uma pista</summary>

`git config --local --get chave` mostra o valor de uma configuração. A chave do nome é `user.name`.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git config --local --get user.name
cd ..
```

A primeira linha mostra `Lia`. A segunda volta para a pasta `aluna`. O nome de autoria é só um texto gravado nos commits; ele pode ser diferente do nome de usuário da sua conta no GitHub.

</details>

## Resumo

- **Controle de versão** guarda o histórico de um projeto: o que mudou, quem mudou, quando e por quê.
- **Git** é o programa que faz isso no seu computador, sem internet nem conta. **GitHub** é um site que guarda cópias de repositórios e ajuda a colaborar.
- Um **repositório** é uma pasta de projeto com a pasta escondida `.git`, onde fica o histórico.
- `git init -b main` cria um repositório com a branch principal chamada `main`.
- `git config user.name` e `user.email` definem a autoria dos commits; `--local` vale só para o repositório atual e `--global`, para todos.
- `git rev-parse --show-toplevel` mostra a raiz do repositório, de qualquer subpasta.
- No laboratório, `aula=$(bash preparar.sh N) && cd "$aula"` cria a pasta de treino da aula N.

[Preparação e fontes oficiais](#/git/referencia)
