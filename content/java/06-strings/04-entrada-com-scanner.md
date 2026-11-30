# Lendo o teclado com Scanner

Até agora, todos os valores dos seus programas estavam escritos no próprio código. Para mudar o nome ou a idade, era preciso editar o arquivo e executar de novo. Programas de verdade **conversam** com quem os usa: pedem dados, esperam a resposta e reagem a ela.

Nesta aula você vai ler o que a pessoa digita no terminal usando a classe `Scanner`. Você também vai conhecer as duas armadilhas mais comuns dessa classe e aprender a lidar com respostas inválidas.

## Seu primeiro programa interativo

```java
import java.util.Scanner;

public class Cadastro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        System.out.println(nome + " tem " + idade + " anos.");
    }
}
```

Execute com `java Cadastro.java`. O programa mostra `Nome: ` e **fica esperando**. Digite um nome e pressione Enter; depois, faça o mesmo com a idade. Exemplo de execução, digitando `Ana Souza` e `25`:

```text
Nome: Ana Souza
Idade: 25
Ana Souza tem 25 anos.
```

O que acontece em cada parte:

- `import java.util.Scanner;` importa a classe, que fica no pacote `java.util`.
- `new Scanner(System.in)` cria um leitor ligado a `System.in`, a **entrada padrão**. No terminal, a entrada padrão é o teclado. Lembre que `System.out`, usado no `println`, é a saída padrão; `System.in` é o caminho contrário.
- `System.out.print("Nome: ")` mostra a pergunta. Usar `print`, e não `println`, faz o cursor ficar na mesma linha da pergunta, e a resposta aparece ao lado dela.
- `sc.nextLine()` **para o programa** até a pessoa pressionar Enter e devolve o que foi digitado, como `String`.
- `sc.nextInt()` faz o mesmo, mas converte o que foi digitado em `int`.

## Os métodos de leitura

| Método | O que lê | Devolve |
|---|---|---|
| `nextLine()` | a linha inteira, com os espaços, até o Enter | `String` |
| `next()` | uma palavra (um trecho até o próximo espaço ou Enter) | `String` |
| `nextInt()` | um número inteiro | `int` |
| `nextDouble()` | um número com casas decimais | `double` |
| `nextBoolean()` | `true` ou `false` | `boolean` |

A diferença entre `nextLine()` e `next()` aparece quando há espaços. Se a pessoa digitar `Maria Silva`, `nextLine()` devolve `Maria Silva`, enquanto `next()` devolve só `Maria`, e o `Silva` fica esperando a próxima leitura.

## Como o `Scanner` lê: a fila de entrada

Para entender as armadilhas desta aula, é preciso saber o que acontece por baixo dos panos. Tudo o que a pessoa digita, **inclusive o Enter**, entra numa fila de caracteres. O Enter vira um caractere de quebra de linha, representado aqui por `⏎`. Cada método de leitura consome uma parte dessa fila, a partir de onde o anterior parou:

```text
A pessoa digita 25, Enter, Recife, Enter:

fila:   2  5  ⏎  R  e  c  i  f  e  ⏎
        ▲
        o Scanner começa a ler daqui
```

- `nextInt()` lê os dígitos `25` e **para antes do `⏎`**, que continua na fila.
- `nextLine()` lê **tudo até o próximo `⏎`**, consome esse `⏎` e devolve o que havia antes dele.

## Armadilha 1: `nextInt()` seguido de `nextLine()`

Veja o que acontece quando um `nextLine()` vem logo depois de um `nextInt()`:

```java
import java.util.Scanner;

public class Armadilha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.println("Idade: " + idade + ", cidade: [" + cidade + "]");
    }
}
```

Exemplo de execução, digitando `25`:

```text
Idade: 25
Cidade: Idade: 25, cidade: []
```

A pessoa nem teve chance de digitar a cidade: o programa mostrou `Cidade: ` e terminou na hora, com a cidade vazia. Pela fila:

```text
fila depois do nextInt():   ⏎
                            ▲
                            nextLine() lê até aqui: não há nada antes do ⏎
```

O `nextInt()` leu `25` e deixou o `⏎` na fila. O `nextLine()` encontrou esse `⏎` logo de cara e devolveu o que havia antes dele: um texto vazio.

A solução é **descartar** o `⏎` que sobrou, com um `nextLine()` extra, antes de ler a próxima linha:

```java
import java.util.Scanner;

public class ArmadilhaCorrigida {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.println("Idade: " + idade + ", cidade: [" + cidade + "]");
    }
}
```

Exemplo de execução, digitando `25` e `Recife`:

```text
Idade: 25
Cidade: Recife
Idade: 25, cidade: [Recife]
```

O `sc.nextLine();` sozinho, sem guardar o resultado, consome o `⏎` que o `nextInt()` deixou. Agora o segundo `nextLine()` espera a pessoa digitar a cidade.

> [!TIP]
> Outra solução, que evita o problema por completo, é ler **tudo** com `nextLine()` e converter o texto quando precisar de um número: `int idade = Integer.parseInt(sc.nextLine());`. Como `nextLine()` sempre consome o `⏎`, nada sobra na fila.

## Armadilha 2: o separador decimal

O `Scanner` segue o **idioma do sistema** para ler números. Num computador configurado em português do Brasil, `nextDouble()` espera **vírgula** como separador decimal (`7,5`). Se a pessoa digitar `7.5`, com ponto, ele lança `InputMismatchException` ("entrada não corresponde ao esperado"):

```java
import java.util.Scanner;

public class Media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nota: ");
        double nota = sc.nextDouble();
        System.out.println("Nota lida: " + nota);
    }
}
```

Exemplo de execução num computador em português do Brasil, digitando `7.5`:

```text
Nota: 7.5
Exception in thread "main" java.util.InputMismatchException
	at java.base/java.util.Scanner.throwFor(Scanner.java:947)
	at java.base/java.util.Scanner.next(Scanner.java:1602)
	at java.base/java.util.Scanner.nextDouble(Scanner.java:2573)
	at Media.main(Media.java:7)
```

Os números de linha das classes internas do Java (as linhas `java.base/...`) podem ser diferentes na sua versão; a última linha, que aponta o seu código, é a que importa. Nesse mesmo computador, digitar `7,5` funciona. Num computador em inglês, é o contrário: `7.5` funciona e `7,5` falha.

Para que o programa se comporte igual em qualquer computador, defina o idioma do `Scanner` com `useLocale`:

```java
import java.util.Locale;
import java.util.Scanner;

public class MediaComLocale {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.print("Nota: ");
        double nota = sc.nextDouble();
        System.out.println("Nota lida: " + nota);
    }
}
```

Exemplo de execução, digitando `7.5`:

```text
Nota: 7.5
Nota lida: 7.5
```

`Locale.US` representa o inglês dos Estados Unidos, em que o separador decimal é o ponto. Agora `nextDouble()` espera `7.5` em qualquer computador. Se preferir a vírgula, use `Locale.forLanguageTag("pt-BR")`.

## Lidando com entradas inválidas

Se a pessoa digitar `abc` quando o programa espera um número, `nextInt()` lança `InputMismatchException`, e o programa para. Para evitar isso, pergunte ao `Scanner` **antes** de ler. O método `hasNextInt()` espera a pessoa digitar algo e responde se o próximo trecho da fila é um inteiro válido, **sem consumi-lo**:

```java
import java.util.Scanner;

public class LerNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        while (!sc.hasNextInt()) {
            String invalido = sc.next();
            System.out.print(invalido + " não é um número. Tente de novo: ");
        }
        int n = sc.nextInt();
        System.out.println("Você digitou " + n);
    }
}
```

Exemplo de execução, digitando `abc` e depois `42`:

```text
Digite um número: abc
abc não é um número. Tente de novo: 42
Você digitou 42
```

1. `hasNextInt()` vê `abc` na fila e responde `false`. O laço começa.
2. `sc.next()` **consome** o `abc`, para tirá-lo da fila. Sem essa linha, `hasNextInt()` veria o mesmo `abc` para sempre, e o laço nunca terminaria.
3. Na volta seguinte, `hasNextInt()` vê `42` e responde `true`. O laço termina, e `nextInt()` lê o número.

Também existem `hasNextDouble()`, `hasNextLine()` e `hasNext()`. Outra forma de validar é ler com `nextLine()` e converter com `Integer.parseInt` dentro de um `try`/`catch`, como você aprendeu no módulo Exceções.

## Testando sem digitar

Digitar as mesmas respostas a cada teste cansa. O `Scanner` também pode ler de uma `String`, que se comporta como se alguém tivesse digitado aquele texto. Cada `\n` faz o papel de um Enter:

```java
import java.util.Scanner;

public class SemTeclado {
    public static void main(String[] args) {
        Scanner sc = new Scanner("Maria Silva\n30\n");
        String primeiro = sc.next();
        String resto = sc.nextLine();
        int idade = sc.nextInt();
        System.out.println("[" + primeiro + "]");
        System.out.println("[" + resto + "]");
        System.out.println(idade);
    }
}
```

Saída esperada:

```text
[Maria]
[ Silva]
30
```

Repare no comportamento de `next()`: ele leu só `Maria`. O `nextLine()` seguinte pegou o resto da linha, incluindo o espaço antes de `Silva`. Esse truque é útil para experimentar como o `Scanner` reage a diferentes entradas.

> [!NOTE]
> Não feche um `Scanner` de `System.in` no meio do programa. `sc.close()` também fecha o `System.in`, e nenhuma leitura do teclado funciona depois disso, nem com outro `Scanner`. Em programas pequenos, deixe-o aberto até o fim. Já um `Scanner` que lê um **arquivo** deve ser fechado, de preferência com try-with-resources, como no módulo Exceções.

## Pratique

**1.** A pessoa digita `10`, Enter, `Ana Paula`, Enter. O que fica em cada variável?

```java
int n = sc.nextInt();
String a = sc.nextLine();
String b = sc.nextLine();
```

<details>
<summary>Ver resposta</summary>

`n` recebe `10`. `a` recebe um texto vazio, porque o `nextLine()` encontra o `⏎` que o `nextInt()` deixou. `b` recebe `Ana Paula`.

</details>

**2.** Num computador em português do Brasil, sem `useLocale`, o que acontece quando a pessoa digita `3.5` para `sc.nextDouble()`? E `3,5`?

<details>
<summary>Ver resposta</summary>

Com `3.5`, lança `InputMismatchException`, porque o `Scanner` espera vírgula. Com `3,5`, lê o valor 3.5 normalmente.

</details>

**3.** Crie o programa `Somatorio.java`, que lê números inteiros até a pessoa digitar `0` e, no fim, mostra a soma. Exemplo de execução, digitando `5`, `10` e `0`:

```text
Número (0 para sair): 5
Número (0 para sair): 10
Número (0 para sair): 0
Soma: 15
```

<details>
<summary>Ver uma pista</summary>

Use um `do-while`: a pergunta precisa aparecer pelo menos uma vez. Leia o número dentro do laço, some-o ao total e repita enquanto ele for diferente de 0.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.Scanner;

public class Somatorio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;
        int n;
        do {
            System.out.print("Número (0 para sair): ");
            n = sc.nextInt();
            soma += n;
        } while (n != 0);
        System.out.println("Soma: " + soma);
    }
}
```

Exemplo de execução, digitando `5`, `10` e `0`:

```text
Número (0 para sair): 5
Número (0 para sair): 10
Número (0 para sair): 0
Soma: 15
```

A variável `n` é declarada **antes** do `do`, porque precisa ser usada na condição do `while`, que fica fora das chaves. Somar o 0 no fim não altera o total.

</details>

## Resumo

- `Scanner sc = new Scanner(System.in);`, com `import java.util.Scanner;`, lê o que a pessoa digita no terminal.
- `nextLine()` lê a linha inteira; `next()`, uma palavra; `nextInt()`, `nextDouble()` e `nextBoolean()` leem e convertem.
- Tudo o que é digitado, inclusive o Enter, entra numa fila. `nextInt()` deixa o Enter na fila, e um `nextLine()` logo depois devolve um texto vazio. Descarte o Enter com um `nextLine()` extra, ou leia tudo com `nextLine()` e converta.
- `nextDouble()` segue o idioma do sistema: em português do Brasil, espera vírgula. `sc.useLocale(Locale.US)` faz aceitar o ponto em qualquer computador.
- `hasNextInt()` confere se a próxima entrada é um inteiro, sem consumi-la. Consuma a entrada inválida com `next()`.
- `new Scanner("texto\n")` simula uma digitação, útil para testes.
- Não feche um `Scanner` de `System.in` no meio do programa.
