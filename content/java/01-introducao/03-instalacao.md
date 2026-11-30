# Instalando o JDK e escolhendo um editor

Nesta aula você vai preparar o computador para programar em Java. Ao final, você terá o JDK 21 instalado, saberá conferir a instalação no terminal, terá uma pasta para os exercícios e terá escolhido um editor para escrever o código.

## 1. Abra um terminal

Boa parte desta trilha usa o **terminal**: uma janela onde você digita comandos de texto e o computador responde também com texto. É por ele que você vai compilar e executar seus programas.

| Sistema | Como abrir |
|---|---|
| Windows | Abra o menu Iniciar, digite **PowerShell** (ou **Terminal**, no Windows 11) e pressione Enter. |
| macOS | Pressione Cmd + Espaço, digite **Terminal** e pressione Enter. |
| Linux | No Ubuntu, pressione Ctrl + Alt + T. Em outras distribuições, procure **Terminal** no menu de aplicativos. |

Deixe essa janela aberta. Você vai usá-la depois de instalar o JDK.

## 2. Instale o JDK 21

Existem várias distribuições gratuitas do JDK. Todas são construídas a partir do mesmo código (o projeto OpenJDK) e funcionam da mesma forma para estudar. Esta aula usa o **Eclipse Temurin**, mantido pela organização Adoptium.

### Windows

1. Acesse **adoptium.net** e abra a página de downloads do Temurin.
2. Escolha a versão **21 (LTS)**, o sistema **Windows**, a arquitetura **x64** e o pacote **JDK** no formato `.msi`. Se o seu computador tiver processador ARM, escolha **aarch64**.
3. Execute o instalador. Na tela de recursos, confira se a opção **Add to PATH** está marcada. Se houver a opção **Set JAVA_HOME variable**, marque-a também.
4. Conclua a instalação e **feche e abra o terminal de novo**. Um terminal aberto antes da instalação não enxerga o JDK recém-instalado.

### macOS

1. Acesse **adoptium.net**, escolha a versão **21 (LTS)**, o sistema **macOS** e o pacote **JDK** no formato `.pkg`. Escolha **aarch64** para Macs com chip Apple (M1 ou mais novo) e **x64** para Macs com processador Intel.
2. Abra o arquivo baixado e siga o instalador.
3. Feche e abra o terminal de novo.

### Linux (Ubuntu e derivados)

No terminal, execute:

```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

O `sudo` pede a sua senha, porque instalar programas exige permissão de administrador. Enquanto você digita a senha, nada aparece na tela; isso é normal. Em outras distribuições, procure o pacote do **OpenJDK 21** no gerenciador de pacotes.

> [!NOTE]
> O **Oracle JDK**, baixado em oracle.com/java, também serve. Para esta trilha, qualquer JDK na versão 21 ou mais nova funciona.

## 3. Confira a instalação

No terminal, digite os dois comandos abaixo, um de cada vez, pressionando Enter depois de cada um:

```text
java -version
javac -version
```

O primeiro mostra a versão da JVM que executa os programas. O segundo mostra a versão do compilador. Com o Temurin, a saída se parece com esta:

```text
openjdk version "21.0.5" 2024-10-15 LTS
OpenJDK Runtime Environment Temurin-21.0.5+11 (build 21.0.5+11-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.5+11 (build 21.0.5+11-LTS, mixed mode, sharing)
```

```text
javac 21.0.5
```

Os números depois do `21` mudam conforme a atualização instalada, e outras distribuições mostram outros nomes. O importante é que os **dois** comandos funcionem e mostrem **21** (ou um número maior) logo no começo da versão.

### Se aparecer "não reconhecido" ou "não encontrado"

Se o terminal responder algo como uma destas mensagens, o sistema não conseguiu localizar o programa:

| Onde | Mensagem (pode variar um pouco) |
|---|---|
| PowerShell | `O termo 'javac' não é reconhecido como nome de cmdlet, função, arquivo de script ou programa operável.` |
| Prompt de Comando (`cmd`) | `'javac' não é reconhecido como um comando interno ou externo, um programa operável ou um arquivo em lotes.` |
| Linux | `javac: comando não encontrado` ou `Comando 'javac' não encontrado, mas pode ser instalado com: ...` |
| macOS | `Unable to locate a Java Runtime.` (para `java` e `javac`) ou `zsh: command not found: javac` |

As causas mais comuns são:

1. **O terminal foi aberto antes da instalação.** Feche-o e abra um novo.
2. **O JDK não está no PATH.** O **PATH** é uma lista de pastas onde o sistema procura programas quando você digita um comando. O instalador precisa colocar a pasta `bin` do JDK nessa lista. No Windows, a forma mais simples de corrigir é executar o instalador de novo e marcar **Add to PATH**.
3. **Foi instalada só uma JRE.** Nesse caso, `java -version` funciona, mas `javac -version` não. Instale o JDK.

### Se aparecer uma versão antiga

Se `java -version` mostrar `1.8` ou `17`, por exemplo, existe outro Java instalado que aparece antes no PATH. O caminho mais simples é desinstalar a versão antiga. Se precisar mantê-la:

- **Windows:** abra o menu Iniciar, digite **variáveis de ambiente** e abra "Editar as variáveis de ambiente do sistema". Clique em **Variáveis de Ambiente**, em **Variáveis do sistema** selecione **Path** e clique em **Editar**. Selecione a linha com a pasta `bin` do JDK 21 e use **Mover para Cima** até ela ficar acima das outras pastas de Java, como `C:\Program Files\Common Files\Oracle\Java\javapath`, que instaladores antigos da Oracle costumam criar. Confirme e abra um terminal novo.
- **Ubuntu e derivados:** escolha a versão com `sudo update-alternatives --config java` e depois `sudo update-alternatives --config javac`, digitando o número da opção do Java 21.

> [!TIP]
> Muitas ferramentas, como editores e sistemas de build, procuram a variável de ambiente **`JAVA_HOME`**. Ela deve apontar para a pasta principal do JDK, **sem** o `bin` no final. Por exemplo: `C:\Program Files\Eclipse Adoptium\jdk-21.0.5.11-hotspot`. Para os exercícios desta trilha, ela não é obrigatória.

## 4. Crie uma pasta para os exercícios

Guarde os programas desta trilha numa pasta só sua. No terminal, digite:

```text
mkdir java-estudos
cd java-estudos
```

- `mkdir` (de *make directory*) cria uma pasta chamada `java-estudos`. Um terminal recém-aberto começa na sua pasta de usuário, então a pasta nova fica em `C:\Users\<seu-usuário>\java-estudos` no Windows, `/Users/<seu-usuário>/java-estudos` no macOS e `/home/<seu-usuário>/java-estudos` no Linux.
- `cd` (de *change directory*) entra nessa pasta. A partir daí, os comandos que você digitar valem para ela.

> [!IMPORTANT]
> Todo terminal novo começa de novo na pasta de usuário. Sempre que abrir um terminal para estudar, digite `cd java-estudos` antes de compilar ou executar seus programas. Se o terminal disser que um arquivo não existe, confira com `pwd` se você está na pasta certa.

No editor de código, abra essa mesma pasta. No VS Code, use **File → Open Folder** (Arquivo → Abrir Pasta) e escolha `java-estudos`. Assim, os arquivos que você criar no editor ficam na pasta em que o terminal está.

Três comandos ajudam a se localizar no terminal. Eles funcionam no PowerShell, no macOS e no Linux:

| Comando | O que faz |
|---|---|
| `pwd` | Mostra em que pasta você está |
| `ls` | Lista os arquivos da pasta atual |
| `cd ..` | Volta para a pasta de cima |

## 5. Escolha onde escrever o código

O código Java é texto puro. Você pode escrevê-lo em qualquer editor, mas um editor feito para programação ajuda muito: colore o código, avisa sobre erros enquanto você digita e completa nomes automaticamente. Três opções gratuitas e populares:

- **VS Code** com a extensão **Extension Pack for Java**, da Microsoft. É leve e tem um terminal embutido (menu **Terminal → New Terminal**), o que facilita acompanhar esta trilha.
- **IntelliJ IDEA**, da JetBrains. É um ambiente completo, feito para Java, com uma versão gratuita.
- **Eclipse IDE**. Tradicional e muito usado em empresas.

> [!TIP]
> Esta trilha compila e executa os programas pelo terminal, para que você entenda cada etapa. IDEs como o IntelliJ e o Eclipse têm um botão **Run** que faz tudo de uma vez e costumam criar uma estrutura de projeto com várias pastas. Elas funcionam bem, mas, no começo, rodar pelo terminal mostra melhor o que está acontecendo.

> [!WARNING]
> Evite editores de documentos, como o Word ou o Google Docs. Eles inserem formatação invisível e trocam aspas retas (`"`) por aspas curvas (`“ ”`), que o compilador não aceita. O Bloco de Notas do Windows funciona, mas, ao salvar, escolha **Todos os arquivos** em "Tipo", para o arquivo não virar `Ola.java.txt`.

## 6. Teste rápido com o jshell

O `jshell` é um terminal interativo do JDK: você digita uma linha de Java, pressiona Enter e vê o resultado na hora, sem criar arquivo nem compilar. Digite `jshell` no terminal e experimente:

```text
jshell
|  Welcome to JShell -- Version 21.0.5
|  For an introduction type: /help intro

jshell> 1 + 2
$1 ==> 3

jshell> 10 * 4
$2 ==> 40

jshell> "Olá, " + "Java"
$3 ==> "Olá, Java"

jshell> /exit
|  Goodbye
```

As linhas que começam com `jshell>` são o que você digita. As outras são respostas do `jshell`:

- `$1 ==> 3` quer dizer "o resultado foi 3, e eu guardei esse resultado com o nome temporário `$1`".
- O sinal `+` entre dois textos junta os textos, em vez de somar.
- `/exit` encerra o `jshell` e devolve o terminal normal.

O `jshell` é ótimo para tirar dúvidas rápidas enquanto você estuda, como "quanto dá esta conta?" ou "esse trecho funciona?".

## Pratique

**1.** Você rodou `java -version` e apareceu a versão 21, mas `javac -version` respondeu "comando não encontrado". O que provavelmente aconteceu?

<details>
<summary>Ver resposta</summary>

Há uma JVM no computador, mas o compilador não está acessível. Ou foi instalada só uma JRE, ou a pasta `bin` do JDK não está no PATH. Instale o JDK 21 (marcando **Add to PATH**, no Windows) e abra um terminal novo.

</details>

**2.** No `jshell`, calcule quantos minutos há em uma semana.

<details>
<summary>Ver resposta</summary>

```text
jshell> 7 * 24 * 60
$1 ==> 10080
```

São 7 dias, cada um com 24 horas de 60 minutos.

</details>

**3.** Dentro da pasta `java-estudos`, qual comando mostra os arquivos que existem nela?

<details>
<summary>Ver resposta</summary>

`ls`. No Prompt de Comando antigo do Windows (`cmd`), o equivalente é `dir`.

</details>

## Resumo

- Instale o **JDK 21** (por exemplo, o Eclipse Temurin) e confira com `java -version` e `javac -version`.
- O **PATH** é a lista de pastas onde o sistema procura comandos. Se o `javac` não for encontrado, o JDK não está instalado ou não está no PATH.
- Depois de instalar, **abra um terminal novo**.
- `mkdir` cria pastas, `cd` entra nelas e `ls` lista os arquivos.
- Use um editor de código, como VS Code, IntelliJ IDEA ou Eclipse. Evite editores de documentos.
- O `jshell` executa trechos de Java na hora, sem criar arquivo.
