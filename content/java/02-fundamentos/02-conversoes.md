# Conversões entre tipos

Na aula anterior você viu que cada variável tem um tipo fixo. Mas valores de tipos diferentes se encontram o tempo todo: uma soma de inteiros vira uma média com casas decimais, um preço com centavos precisa ser mostrado em reais inteiros, um número digitado pelo usuário chega como texto. Nesta aula você vai aprender quando o Java converte sozinho, quando você precisa pedir a conversão e o que pode dar errado em cada caso.

## Conversão automática (widening)

Pense em despejar a água de um copo numa jarra. A jarra é maior, então a água sempre cabe. Com tipos numéricos acontece o mesmo: quando o tipo de destino comporta todos os valores do tipo de origem, o Java converte **automaticamente**, sem você pedir. Essa conversão se chama *widening* (alargamento).

```java
public class Alargamento {
    public static void main(String[] args) {
        int inteiro = 42;
        long grande = inteiro;
        double decimal = inteiro;
        System.out.println(grande);
        System.out.println(decimal);
    }
}
```

Saída esperada:

```text
42
42.0
```

O valor de `inteiro` foi copiado para um `long` e para um `double`. Repare que o `double` mostra `42.0`: o número é o mesmo, mas agora está guardado num tipo que tem casas decimais.

A conversão automática segue esta ordem, do menor para o maior:

```text
byte → short → int → long → float → double
                ↑
              char
```

Qualquer tipo pode ir automaticamente para um tipo à sua direita. O `char` também vira `int` sozinho, porque cada caractere tem um código numérico na tabela Unicode: `'A'` é 65, `'B'` é 66, e assim por diante.

> [!NOTE]
> A conversão automática nunca gera erro, mas nem sempre é exata. As conversões `int` → `float`, `long` → `float` e `long` → `double` podem perder precisão em números muito grandes. Por exemplo, `float f = 16777217;` guarda 16.777.216 e, ao ser impresso, aparece como `1.6777216E7`. O `E7` é notação científica: significa "multiplicado por 10 elevado a 7". O valor fica perto, mas o último dígito se perde. Com números do dia a dia, isso não acontece.

## Conversão manual (cast ou narrowing)

No caminho contrário, da jarra para o copo, a água pode transbordar. Converter um `double` em `int` perde as casas decimais; converter um `int` grande em `byte` pode não caber. Por isso, o Java **não** faz essa conversão sozinho:

```java
public class SemCast {
    public static void main(String[] args) {
        double preco = 9.99;
        int reais = preco;
    }
}
```

```text
SemCast.java:4: error: incompatible types: possible lossy conversion from double to int
        int reais = preco;
                    ^
1 error
```

A mensagem diz: "possível perda na conversão de `double` para `int`". O compilador está avisando que informação pode se perder e quer que você confirme que sabe disso.

Você confirma com um **cast**: o tipo de destino entre parênteses, antes do valor. Essa conversão se chama *narrowing* (estreitamento).

```java
public class ComCast {
    public static void main(String[] args) {
        double preco = 9.99;
        int reais = (int) preco;
        System.out.println(reais);

        int valor = 130;
        byte pequeno = (byte) valor;
        System.out.println(pequeno);
    }
}
```

Saída esperada:

```text
9
-126
```

Dois detalhes surpreendem quem está começando.

**O cast para inteiro corta as casas decimais; ele não arredonda.** `(int) 9.99` resulta em `9`, não em `10`. Esse corte se chama **truncar**. Com números negativos acontece o mesmo: `(int) -9.99` resulta em `-9`.

**Um valor que não cabe "dá a volta".** O tipo `byte` vai de −128 a 127. O número 130 passa 3 do limite, então a contagem recomeça do outro extremo: 128 vira −128, 129 vira −127 e 130 vira −126. É parecido com o hodômetro de um carro antigo, que volta a 000000 depois de 999999. O Java não avisa quando isso acontece: o cast diz "eu assumo o risco".

> [!WARNING]
> Para **arredondar** em vez de truncar, use `Math.round`. `Math.round(9.99)` devolve `10`. O resultado é do tipo `long`, então, para guardá-lo num `int`, faça um cast: `int reais = (int) Math.round(9.99);`. Valores terminados em `.5` são arredondados para cima: `Math.round(2.5)` dá `3`.

## Tipos misturados numa conta

Quando uma operação envolve dois tipos numéricos diferentes, o Java converte o menor para o maior antes de calcular. Um `int` somado a um `double` resulta num `double`.

Há uma armadilha clássica: quando **os dois lados** da divisão são `int`, a conta é feita entre inteiros e a parte decimal é descartada, **antes** de o resultado ser guardado. Veja o cálculo de uma média:

```java
public class Media {
    public static void main(String[] args) {
        int soma = 17;
        int quantidade = 2;

        double errada = soma / quantidade;
        double certa = (double) soma / quantidade;

        System.out.println(errada);
        System.out.println(certa);
    }
}
```

Saída esperada:

```text
8.0
8.5
```

Na primeira conta, `17 / 2` é feita entre dois `int` e dá `8`. Só depois esse `8` é convertido para `double` (`8.0`), e a metade já se perdeu. Na segunda, o cast transforma `soma` em `17.0` antes da divisão. Como agora um dos lados é `double`, a conta inteira é feita com casas decimais e dá `8.5`.

A próxima aula, sobre operadores, volta a esse comportamento da divisão.

## Texto ↔ número

Um número e um texto que contém dígitos são coisas diferentes para o Java. O número `42` serve para fazer contas; o texto `"42"` é uma sequência de dois caracteres, `4` e `2`. Veja a diferença:

```java
public class TextoOuNumero {
    public static void main(String[] args) {
        int numero = 42;
        String texto = "42";
        System.out.println(numero + 1);
        System.out.println(texto + 1);
    }
}
```

Saída esperada:

```text
43
421
```

Com o número, `+ 1` soma. Com o texto, `+ 1` **junta** o caractere `1` no final.

Essa diferença importa porque muitos dados chegam ao programa como texto: o que o usuário digita, o conteúdo de um arquivo, um campo de formulário. Para fazer contas com eles, é preciso converter.

### De texto para número

```java
public class Converter {
    public static void main(String[] args) {
        int idade = Integer.parseInt("42");
        double nota = Double.parseDouble("7.5");
        System.out.println(idade + 1);
        System.out.println(nota * 2);
    }
}
```

Saída esperada:

```text
43
15.0
```

- `Integer.parseInt(texto)` lê o texto e devolve o `int` correspondente.
- `Double.parseDouble(texto)` faz o mesmo para números com casas decimais. O texto precisa usar **ponto** como separador: `"7.5"`, não `"7,5"`.

### De número para texto

```java
String texto = String.valueOf(42);   // "42"
String outro = "" + 42;              // também vira "42"
```

`String.valueOf` converte qualquer valor em texto. O segundo jeito aproveita a regra do `+`: quando um dos lados é texto (mesmo um texto vazio, `""`), o resultado é texto.

### Quando o texto não é um número

Se o texto não representar um número válido, a conversão falha **enquanto o programa roda**:

```java
public class TextoInvalido {
    public static void main(String[] args) {
        int valor = Integer.parseInt("abc");
        System.out.println(valor);
    }
}
```

```text
Exception in thread "main" java.lang.NumberFormatException: For input string: "abc"
	at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
	at java.base/java.lang.Integer.parseInt(Integer.java:662)
	at java.base/java.lang.Integer.parseInt(Integer.java:778)
	at TextoInvalido.main(TextoInvalido.java:3)
```

Esse código **compila sem erro**, porque o compilador só confere que o argumento é uma `String`; ele não analisa o conteúdo do texto. O problema só aparece ao executar. Um erro que acontece durante a execução se chama **exceção**. A mensagem traz o nome da exceção (`NumberFormatException`, erro de formato de número), o motivo (`For input string: "abc"`, para o texto "abc") e, nas linhas com `at`, o caminho até o erro. A última linha aponta o seu código: `TextoInvalido.java:3`, a linha 3.

O mesmo acontece com `Double.parseDouble("7,5")`, por causa da vírgula. O módulo Exceções ensina a tratar esses erros para o programa não parar.

## Autoboxing: primitivos e suas classes empacotadoras

Cada tipo primitivo tem uma **classe empacotadora** (*wrapper*, em inglês) correspondente, que "embrulha" o valor primitivo num objeto:

| Primitivo | Classe empacotadora |
|---|---|
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `float` | `Float` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

Você já usou duas delas: `Integer.parseInt` e `Double.parseDouble` são métodos das classes `Integer` e `Double`. Essas classes também guardam informações úteis, como `Integer.MAX_VALUE`, o maior valor que cabe num `int`.

O Java converte entre o primitivo e a classe empacotadora automaticamente:

```java
public class Caixa {
    public static void main(String[] args) {
        Integer caixa = 10;
        int solto = caixa;
        System.out.println(solto + 5);
    }
}
```

Saída esperada:

```text
15
```

- **Autoboxing** é a conversão automática do primitivo para a classe: `int` → `Integer`, na linha `Integer caixa = 10;`.
- **Unboxing** é o caminho contrário: `Integer` → `int`, na linha `int solto = caixa;`.

> [!TIP]
> Por que isso importa? As coleções do Java, como `ArrayList`, só guardam objetos, nunca primitivos. Por isso se escreve `ArrayList<Integer>`, e não `ArrayList<int>`. Graças ao autoboxing, você adiciona e lê números normalmente, e o Java faz a conversão. Você verá isso no módulo Coleções.

## Pratique

**1.** Sem executar, diga o que cada linha mostra:

```java
System.out.println((int) 7.8);
System.out.println(Math.round(7.8));
System.out.println(7 / 2);
System.out.println(7 / 2.0);
System.out.println("7" + 2);
```

<details>
<summary>Ver resposta</summary>

```text
7
8
3
3.5
72
```

O cast trunca (7), `Math.round` arredonda (8), a divisão entre inteiros descarta a parte decimal (3), basta um lado decimal para a conta ter casas decimais (3.5) e o `+` com texto junta (`"72"`).

</details>

**2.** Quais destas linhas compilam? Para as que não compilam, diga como corrigir.

```java
double a = 10;
int b = 3.5;
long c = 100;
int d = (int) 3.5;
```

<details>
<summary>Ver resposta</summary>

Compilam `double a = 10;` (int → double é automático), `long c = 100;` (int → long é automático) e `int d = (int) 3.5;` (o cast confirma a conversão; `d` vale 3).

`int b = 3.5;` não compila, porque double → int pode perder informação. Corrija com um cast, `int b = (int) 3.5;`, ou mude o tipo para `double b = 3.5;`.

</details>

**3.** Um programa recebe a idade como texto: `String entrada = "17";`. Escreva um programa `Maioridade.java` que converta essa entrada em número e mostre quantos anos faltam para a pessoa completar 18.

<details>
<summary>Ver uma pista</summary>

Use `Integer.parseInt(entrada)` para obter um `int` e depois calcule `18 - idade`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Maioridade {
    public static void main(String[] args) {
        String entrada = "17";
        int idade = Integer.parseInt(entrada);
        int faltam = 18 - idade;
        System.out.println("Faltam " + faltam + " ano(s) para os 18.");
    }
}
```

Saída esperada:

```text
Faltam 1 ano(s) para os 18.
```

</details>

## Resumo

- **Widening** (do tipo menor para o maior, como `int` → `double`) é automático.
- **Narrowing** (do maior para o menor, como `double` → `int`) exige um **cast**: `(int) valor`.
- O cast para inteiro **trunca**: `(int) 9.99` dá `9`. Para arredondar, use `Math.round`.
- Um valor que não cabe no tipo de destino "dá a volta": `(byte) 130` dá `-126`.
- Divisão entre dois `int` descarta a parte decimal. Converta um dos lados para `double` antes de dividir.
- `Integer.parseInt` e `Double.parseDouble` convertem texto em número. Texto inválido lança `NumberFormatException` durante a execução.
- Cada primitivo tem uma classe empacotadora (`int` ↔ `Integer`). A conversão entre eles é automática: **autoboxing** e **unboxing**.
