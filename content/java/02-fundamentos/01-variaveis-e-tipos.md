# Variáveis e tipos primitivos

Quase todo programa precisa **lembrar** informações enquanto roda: a idade de uma pessoa, o preço de um produto, o nome de quem fez login, se um pedido já foi pago. Nesta aula você vai aprender a guardar essas informações em **variáveis** e a escolher o **tipo** certo para cada uma.

## O que é uma variável

Uma variável é um espaço na memória do computador que tem:

- um **nome**, que você usa para se referir a ela no código;
- um **tipo**, que diz que espécie de valor ela pode guardar (número inteiro, número com vírgula, texto...);
- um **valor**, o conteúdo guardado naquele momento.

Imagine uma caixa com uma etiqueta. A etiqueta é o nome (`idade`), o formato da caixa é o tipo (só cabem números inteiros) e o que está dentro é o valor (`25`). Você pode trocar o conteúdo da caixa quantas vezes quiser, mas o formato dela não muda.

## Criando e usando variáveis

Em Java, você escreve **primeiro o tipo** e **depois o nome**. Crie o arquivo `Ficha.java`:

```java
public class Ficha {
    public static void main(String[] args) {
        int idade = 25;
        double altura = 1.68;
        boolean estudando = true;
        char inicial = 'A';
        String nome = "Ana";

        System.out.println(nome);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(estudando);
        System.out.println(inicial);
    }
}
```

Execute com `java Ficha.java`. Saída esperada:

```text
Ana
25
1.68
true
A
```

Repare que `System.out.println(idade)` mostra o **valor** guardado (`25`), e não a palavra "idade". Sem aspas, `idade` é o nome de uma variável; com aspas, `"idade"` seria um texto qualquer.

Cada linha de criação tem o mesmo formato:

```text
int      idade   =   25   ;
 │         │     │    │
tipo     nome    │  valor inicial
                 └─ "recebe"
```

> [!IMPORTANT]
> Em Java, o sinal `=` **não** quer dizer "é igual a". Ele quer dizer **"recebe"**: `idade = 25` se lê "idade recebe 25". Para comparar dois valores, Java usa `==`, que você verá na aula de operadores.

### Declarar, atribuir e reatribuir

Criar a variável e dar um valor a ela podem ser passos separados:

- **Declarar** é criar a variável, informando tipo e nome: `int pontos;`
- **Atribuir** é guardar um valor nela: `pontos = 10;`
- Fazer os dois na mesma linha é **inicializar**: `int pontos = 10;`

Depois de criada, a variável pode receber outros valores. O valor antigo é substituído:

```java
public class Pontos {
    public static void main(String[] args) {
        int pontos;
        pontos = 10;
        System.out.println(pontos);

        pontos = 15;
        System.out.println(pontos);

        pontos = pontos + 5;
        System.out.println(pontos);
    }
}
```

Saída esperada:

```text
10
15
20
```

A linha `pontos = pontos + 5;` pode parecer estranha numa primeira leitura, mas lembre que `=` significa "recebe". O Java calcula primeiro o lado direito (`pontos + 5`, ou seja, `15 + 5`, que dá `20`) e só depois guarda o resultado em `pontos`.

Repare também que o tipo aparece **só na declaração**. Nas linhas seguintes, você usa apenas o nome. Escrever `int pontos = 15;` de novo causaria um erro, porque a variável `pontos` já existe.

### Juntando texto e variáveis

Para mostrar um texto e um valor na mesma linha, use `+` entre eles. Quando um dos lados é texto, o `+` **junta** em vez de somar:

```java
public class Mensagem {
    public static void main(String[] args) {
        String nome = "Ana";
        int idade = 25;
        System.out.println("Nome: " + nome);
        System.out.println(nome + " tem " + idade + " anos.");
    }
}
```

Saída esperada:

```text
Nome: Ana
Ana tem 25 anos.
```

Os espaços dentro das aspas, como em `" tem "`, fazem parte do texto. Sem eles, a saída seria `Anatem25anos.`

## Regras para nomes

O nome de uma variável precisa seguir algumas regras, senão o código não compila:

- Pode ter letras, números, `_` e `$`, mas **não pode começar com número**. `nota1` é válido; `1nota` não é.
- Não pode ter espaços. `nota final` não é um nome válido.
- Não pode ser uma **palavra reservada** do Java, como `class`, `int`, `public` ou `if`.
- Maiúsculas e minúsculas contam: `idade` e `Idade` são variáveis diferentes.

Além das regras, existe uma **convenção** que todo programador Java segue: nomes de variáveis em **camelCase**, começando com letra minúscula e com cada palavra seguinte começando com maiúscula: `idade`, `precoTotal`, `quantidadeDeAlunos`.

> [!TIP]
> Prefira nomes que expliquem o conteúdo. `precoTotal` diz muito mais que `p` ou `x`. Evite acentos e cedilha em nomes: o Java aceita `preço`, mas isso causa problemas em alguns editores e sistemas. Acentos dentro de textos entre aspas, como `"Olá"`, não têm problema.

## O tipo não muda: tipagem estática

Java é uma linguagem **estaticamente tipada**: o tipo de cada variável é definido no código e o compilador confere, **antes** de o programa rodar, se cada valor combina com o tipo da variável. Tente guardar um texto numa variável `int`:

```java
public class TipoErrado {
    public static void main(String[] args) {
        int idade = "vinte";
    }
}
```

```text
TipoErrado.java:3: error: incompatible types: String cannot be converted to int
        int idade = "vinte";
                    ^
1 error
```

A mensagem diz: "tipos incompatíveis: `String` não pode ser convertido em `int`". O compilador impede o erro antes que ele chegue ao usuário. Em linguagens sem essa verificação, o mesmo problema só apareceria com o programa já rodando.

## Valores literais

Um **literal** é um valor escrito diretamente no código. Cada tipo de valor tem a sua forma de escrever:

| Valor | Como escrever | Exemplo |
|---|---|---|
| Número inteiro | Só os dígitos | `25`, `-3`, `0` |
| Número com casas decimais | Com **ponto**, nunca vírgula | `1.68`, `9.99`, `-0.5` |
| Um caractere | Entre **aspas simples** | `'A'`, `'7'`, `'?'` |
| Texto | Entre **aspas duplas** | `"Ana"`, `"Olá, mundo!"` |
| Verdadeiro ou falso | As palavras `true` e `false`, em minúsculas | `true` |

> [!WARNING]
> Em Java, o separador decimal é o **ponto**: `1.68`. Escrever `1,68` não é um número com vírgula; o compilador interpreta a vírgula como separador de outra coisa e acusa erro.

## Os 8 tipos primitivos

Os tipos mais básicos do Java se chamam **primitivos**. São oito, e eles se diferenciam pelo tipo de valor e pelo **tamanho** que ocupam na memória, medido em **bits**. Quanto mais bits, maior a faixa de valores que cabe na variável.

| Tipo | Tamanho | O que guarda | Exemplo |
|---|---|---|---|
| `byte` | 8 bits | inteiros de −128 a 127 | `byte b = 100;` |
| `short` | 16 bits | inteiros de −32.768 a 32.767 | `short s = 2000;` |
| `int` | 32 bits | inteiros de cerca de −2,1 bilhões a 2,1 bilhões | `int x = 42;` |
| `long` | 64 bits | inteiros enormes; use o sufixo `L` | `long n = 10_000_000_000L;` |
| `float` | 32 bits | números com casas decimais, menos precisos; use o sufixo `f` | `float f = 1.5f;` |
| `double` | 64 bits | números com casas decimais; é o padrão do Java | `double d = 3.14;` |
| `char` | 16 bits | um único caractere (padrão Unicode) | `char c = 'A';` |
| `boolean` | não definido pela especificação | `true` ou `false` | `boolean ok = true;` |

> [!NOTE]
> Um **bit** é a menor unidade de informação do computador: vale 0 ou 1. Com 8 bits, existem 2⁸ = 256 combinações diferentes. Por isso o `byte` guarda 256 valores: de −128 a 127, contando o zero. Cada bit a mais dobra a quantidade de valores possíveis.

Você não precisa decorar as faixas. Na prática, quatro tipos resolvem a maior parte dos casos:

- **`int`** para números inteiros: idades, quantidades, contadores.
- **`double`** para números com casas decimais: alturas, médias, medidas.
- **`boolean`** para respostas de sim ou não: "está logado?", "o pedido foi pago?".
- **`char`** para um caractere isolado. Para textos, use `String`, explicada logo abaixo.

Use `long` quando o número pode passar de 2,1 bilhões, como a população mundial ou uma contagem de milissegundos.

### Por que existem os sufixos `L` e `f`

Quando você escreve um número inteiro no código, o Java o trata como `int`. Um literal maior que o limite do `int` não compila, mesmo que a variável seja `long`:

```java
public class Grande {
    public static void main(String[] args) {
        long populacao = 8000000000;
    }
}
```

```text
Grande.java:3: error: integer number too large
        long populacao = 8000000000;
                         ^
1 error
```

O `L` no final avisa que o literal já é um `long`: `long populacao = 8000000000L;`. Da mesma forma, um número com ponto é tratado como `double`. Para guardá-lo num `float`, use o sufixo `f`: `float preco = 1.5f;`. Sem ele, o compilador acusa `possible lossy conversion from double to float` (possível perda na conversão de `double` para `float`).

> [!TIP]
> O `_` dentro de números, como em `10_000_000_000L`, serve só para facilitar a leitura, como o ponto em "10.000.000.000". Ele é aceito desde o Java 7 e não muda o valor.

## `String` não é primitivo

Para guardar textos, Java usa `String`. Ela **não** é um dos 8 primitivos: é uma **classe** da biblioteca padrão (o nome completo é `java.lang.String`). Por enquanto, a diferença prática é esta: valores de uma classe trazem **métodos**, que são ações que você pode pedir ao valor. Você chama um método escrevendo um ponto depois da variável:

```java
public class Textos {
    public static void main(String[] args) {
        String nome = "Ana Souza";
        System.out.println(nome.length());
        System.out.println(nome.toUpperCase());
    }
}
```

Saída esperada:

```text
9
ANA SOUZA
```

- `nome.length()` devolve a quantidade de caracteres do texto. O espaço também conta, por isso o resultado é 9.
- `nome.toUpperCase()` devolve o texto em letras maiúsculas.

Repare que `String` começa com letra maiúscula, enquanto `int`, `double` e os outros primitivos começam com minúscula. Em Java, nomes de classes começam com maiúscula. O módulo Strings e Entrada mostra muitos outros métodos e explica por que textos se comparam com `.equals()`, e não com `==`.

## Variáveis locais precisam de valor antes do uso

Uma variável criada dentro de um método, como as que estão dentro do `main`, se chama variável **local**. Ela não recebe nenhum valor automático. Se você tentar ler a variável antes de guardar algo nela, o código não compila:

```java
public class SemValor {
    public static void main(String[] args) {
        int total;
        System.out.println(total);
    }
}
```

```text
SemValor.java:4: error: variable total might not have been initialized
        System.out.println(total);
                           ^
1 error
```

A mensagem diz: "a variável `total` pode não ter sido inicializada". Para corrigir, dê um valor antes de usar: `int total = 0;`.

> [!WARNING]
> Valores padrão, como `0` para `int` e `false` para `boolean`, só existem para **atributos de classes** e **posições de arrays**, que você vai conhecer mais adiante. Variáveis locais nunca recebem valor padrão.

## Constantes com `final`

Alguns valores não devem mudar depois de definidos, como o valor de π ou a nota mínima para aprovação. Para isso, use `final` antes do tipo. Uma variável `final` recebe um valor uma única vez:

```java
public class Constante {
    public static void main(String[] args) {
        final double PI = 3.14159;
        PI = 3;
    }
}
```

```text
Constante.java:4: error: cannot assign a value to final variable PI
        PI = 3;
        ^
1 error
```

A mensagem diz: "não é possível atribuir um valor à variável final `PI`". Por convenção, constantes são escritas em **letras maiúsculas**, com `_` separando as palavras: `PI`, `NOTA_MINIMA`, `TAXA_DE_JUROS`.

## Pratique

**1.** Sem executar, diga o que este programa mostra:

```java
public class Previsao {
    public static void main(String[] args) {
        int vidas = 3;
        vidas = vidas - 1;
        vidas = vidas + 2;
        System.out.println("Vidas: " + vidas);
    }
}
```

<details>
<summary>Ver resposta</summary>

Saída esperada:

```text
Vidas: 4
```

`vidas` começa com 3, passa a 2 (3 − 1) e depois a 4 (2 + 2).

</details>

**2.** Qual tipo você usaria para cada informação? (a) a quantidade de alunos de uma turma; (b) a temperatura com uma casa decimal; (c) se uma porta está aberta; (d) o nome de uma cidade; (e) a letra de uma alternativa de prova.

<details>
<summary>Ver resposta</summary>

(a) `int`; (b) `double`; (c) `boolean`; (d) `String`; (e) `char`.

</details>

**3.** Quais destes nomes de variável são inválidos? `totalVendas`, `2lugar`, `nome completo`, `_temp`, `class`, `idadeMaxima`.

<details>
<summary>Ver resposta</summary>

São inválidos `2lugar` (começa com número), `nome completo` (tem espaço) e `class` (palavra reservada). Os outros são válidos, e `totalVendas` e `idadeMaxima` seguem a convenção camelCase.

</details>

**4.** Crie o arquivo `Produto.java` com variáveis para o nome de um produto (`"Caderno"`), o preço (`12.5`) e a quantidade em estoque (`40`). Mostre exatamente:

```text
Produto: Caderno
Preço: 12.5
Estoque: 40 unidades
```

<details>
<summary>Ver uma pista</summary>

Use `String` para o nome, `double` para o preço e `int` para a quantidade. Junte os textos e as variáveis com `+`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Produto {
    public static void main(String[] args) {
        String nome = "Caderno";
        double preco = 12.5;
        int estoque = 40;
        System.out.println("Produto: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Estoque: " + estoque + " unidades");
    }
}
```

Saída esperada:

```text
Produto: Caderno
Preço: 12.5
Estoque: 40 unidades
```

</details>

## Resumo

- Uma variável tem **nome**, **tipo** e **valor**. Em Java, o tipo vem antes do nome: `int idade = 25;`.
- O `=` significa **"recebe"**. O lado direito é calculado primeiro e depois guardado na variável.
- Java é **estaticamente tipado**: o compilador confere os tipos antes de o programa rodar.
- Existem **8 primitivos**: `byte`, `short`, `int`, `long`, `float`, `double`, `char` e `boolean`. No dia a dia, use principalmente `int`, `double`, `boolean` e `char`.
- `String` guarda textos e é uma **classe**, não um primitivo. Por isso tem métodos como `length()` e `toUpperCase()`.
- Variáveis **locais** precisam receber um valor antes de serem lidas.
- `final` cria uma constante, que recebe valor uma única vez.
