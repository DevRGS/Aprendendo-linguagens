# Condicionais: if e switch

Até agora, seus programas executaram todas as linhas, de cima para baixo, sempre do mesmo jeito. Programas úteis precisam **tomar decisões**: mostrar "aprovado" ou "reprovado" conforme a nota, cobrar frete só abaixo de certo valor, liberar o acesso só com a senha certa. Nesta aula você vai aprender as duas estruturas de decisão do Java: o `if` e o `switch`.

## `if`: executar só quando a condição é verdadeira

O `if` (se, em inglês) recebe uma **condição** entre parênteses. Se ela for `true`, o bloco entre chaves é executado. Se for `false`, o bloco é pulado e o programa continua depois dele.

```text
if (condição) {
    // executa só quando a condição é true
}
```

A condição precisa ser um `boolean`: uma comparação (`nota >= 60`), uma combinação com `&&` e `||`, ou uma variável `boolean`.

```java
public class Frete {
    public static void main(String[] args) {
        double total = 80.0;
        if (total < 100) {
            System.out.println("Frete: R$ 15");
        }
        System.out.println("Obrigado pela compra!");
    }
}
```

Saída esperada:

```text
Frete: R$ 15
Obrigado pela compra!
```

Como `80.0 < 100` é `true`, a mensagem do frete aparece. Mude `total` para `120.0` e execute de novo: só a segunda linha aparece, porque a condição passa a ser `false` e o bloco é pulado. A última linha está **fora** do `if`, então sempre roda.

## `if` / `else`: um caminho ou outro

O `else` (senão) define o que fazer quando a condição é falsa. Exatamente **um** dos dois blocos é executado:

```java
public class Aprovacao {
    public static void main(String[] args) {
        double nota = 5.5;
        if (nota >= 6) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }
}
```

Saída esperada:

```text
Reprovado
```

## `else if`: várias possibilidades

Quando há mais de dois caminhos, encadeie testes com `else if`. O Java testa as condições **de cima para baixo** e executa o bloco da **primeira** que for verdadeira. As outras nem são testadas. Se nenhuma for verdadeira, executa o `else` final, se houver.

```java
public class Conceito {
    public static void main(String[] args) {
        int nota = 85;
        if (nota >= 90) {
            System.out.println("A");
        } else if (nota >= 70) {
            System.out.println("B");
        } else {
            System.out.println("C");
        }
    }
}
```

Saída esperada:

```text
B
```

Acompanhe com `nota = 85`:

1. `85 >= 90`? Falso. Pula o primeiro bloco.
2. `85 >= 70`? Verdadeiro. Imprime `B` e sai da estrutura inteira.
3. O `else` não é executado, porque um bloco anterior já rodou.

> [!IMPORTANT]
> A **ordem** dos testes importa. Teste primeiro a condição mais exigente. Se `nota >= 70` viesse antes de `nota >= 90`, uma nota 95 entraria no primeiro teste verdadeiro e receberia `B`, e o `A` nunca apareceria.

## Combinando condições

Use os operadores lógicos da aula anterior para testar várias coisas de uma vez:

```java
public class Entrada {
    public static void main(String[] args) {
        int idade = 16;
        boolean acompanhado = true;
        if (idade >= 18 || acompanhado) {
            System.out.println("Entrada liberada");
        } else {
            System.out.println("Entrada negada");
        }
    }
}
```

Saída esperada:

```text
Entrada liberada
```

A pessoa tem 16 anos, mas está acompanhada. Com `||`, basta uma das condições ser verdadeira.

Também é possível colocar um `if` dentro de outro. Isso se chama **aninhar**. Use quando a segunda pergunta só faz sentido depois da primeira, mas evite muitos níveis: código com quatro ou cinco `if` aninhados fica difícil de acompanhar.

## Erros comuns com `if`

### Usar `=` em vez de `==`

```java
public class Igualdade {
    public static void main(String[] args) {
        int x = 5;
        if (x = 5) {
            System.out.println("cinco");
        }
    }
}
```

```text
Igualdade.java:4: error: incompatible types: int cannot be converted to boolean
        if (x = 5) {
              ^
1 error
```

`x = 5` **guarda** 5 em `x` e o resultado é o número 5, não um `boolean`. O `if` precisa de `true` ou `false`. A correção é usar `==`: `if (x == 5)`.

### Colocar `;` depois do `if`

Este erro é traiçoeiro, porque o código compila:

```java
public class PontoEVirgula {
    public static void main(String[] args) {
        int x = 1;
        if (x > 5); {
            System.out.println("maior que 5");
        }
    }
}
```

Saída esperada (errada, mas é o que acontece):

```text
maior que 5
```

O `;` logo depois de `if (x > 5)` encerra o `if` com uma instrução vazia. O bloco entre chaves passa a ser um bloco solto, que sempre roda. Nunca coloque `;` entre o `)` do `if` e a `{`.

### Esquecer as chaves

As chaves podem ser omitidas quando o bloco tem uma única instrução, mas isso esconde armadilhas. Sem chaves, **só a primeira instrução** fica dentro do `if`, mesmo que o recuo sugira outra coisa:

```java
public class SemChaves {
    public static void main(String[] args) {
        int saldo = 50;
        if (saldo > 100)
            System.out.println("Saldo alto");
            System.out.println("Pode investir");
    }
}
```

Saída esperada:

```text
Pode investir
```

A segunda mensagem aparece mesmo com saldo baixo: o recuo engana, mas, para o Java, ela está fora do `if`.

> [!TIP]
> Use sempre chaves `{ }`, mesmo com uma linha só. Elas deixam claro onde o bloco termina e evitam esse tipo de bug.

## `switch`: comparar um valor com várias opções

Quando você precisa comparar **uma mesma variável** com vários valores fixos, uma sequência de `else if` fica repetitiva. O `switch` organiza esse caso. Ele recebe um valor e procura, entre os `case`, aquele que é igual a esse valor.

### `switch` clássico (com `:`)

```java
public class DiaDaSemana {
    public static void main(String[] args) {
        int dia = 2;
        switch (dia) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            default:
                System.out.println("Outro dia");
        }
    }
}
```

Saída esperada:

```text
Segunda
```

- `switch (dia)` define o valor a comparar.
- Cada `case 1:`, `case 2:`... é um ponto de entrada. O Java pula para o `case` cujo valor é igual a `dia` e começa a executar dali.
- `break` encerra o `switch`, e o programa continua depois da `}` final.
- `default` é executado quando nenhum `case` combina. É opcional, como o `else`.

### A pegadinha do fall-through

No `switch` clássico, o `case` só marca **onde a execução começa**. Sem `break`, a execução **continua** pelos `case` seguintes, mesmo que o valor não combine com eles. Esse comportamento se chama *fall-through* (cair através):

```java
public class FallThrough {
    public static void main(String[] args) {
        int x = 2;
        switch (x) {
            case 1: System.out.print("A");
            case 2: System.out.print("B");
            case 3: System.out.print("C");
                break;
            default: System.out.print("D");
        }
        System.out.println();
    }
}
```

Saída esperada:

```text
BC
```

Com `x = 2`, a execução entra no `case 2` e imprime `B`. Como não há `break`, continua no `case 3` e imprime `C`. O `break` do `case 3` encerra o `switch` antes do `default`.

> [!CAUTION]
> Esquecer o `break` é uma das pegadinhas mais famosas do Java. Às vezes, o fall-through é usado de propósito, para vários valores compartilharem o mesmo código, como em `case 1: case 7: System.out.println("Fim de semana"); break;`. Fora isso, termine cada `case` com `break`.

### `switch` com seta (Java 14+)

A forma moderna usa `->` em vez de `:`. Ela **não tem fall-through**: só o código do `case` escolhido é executado, sem precisar de `break`. Um `case` pode listar vários valores separados por vírgula:

```java
public class TipoDeDia {
    public static void main(String[] args) {
        int dia = 7;
        switch (dia) {
            case 1, 7 -> System.out.println("Fim de semana");
            case 2, 3, 4, 5, 6 -> System.out.println("Dia útil");
            default -> System.out.println("Dia inválido");
        }
    }
}
```

Saída esperada:

```text
Fim de semana
```

### `switch` que produz um valor

O `switch` com seta também pode **produzir um valor**, que você guarda numa variável. Nesse caso ele se chama **expressão `switch`**, e termina com `;` depois da `}`:

```java
public class NomeDoDia {
    public static void main(String[] args) {
        int dia = 1;
        String nome = switch (dia) {
            case 1 -> "Domingo";
            case 7 -> "Sábado";
            default -> "Dia útil";
        };
        System.out.println(nome);
    }
}
```

Saída esperada:

```text
Domingo
```

Como a variável `nome` precisa receber algum valor em qualquer situação, a expressão `switch` precisa cobrir **todos** os valores possíveis. Com um `int`, isso significa ter um `default`. Sem ele, o compilador acusa `the switch expression does not cover all possible input values` ("a expressão switch não cobre todos os valores de entrada possíveis").

### Que tipos o `switch` aceita

O valor testado pelo `switch` pode ser `int` e os inteiros menores (`byte` e `short`), `char`, `String`, enums (um tipo que você conhecerá mais adiante) e as classes empacotadoras desses tipos, como `Integer`. Ele **não** aceita os primitivos `long`, `float`, `double` nem `boolean`. Para eles, use `if`.

```java
public class Saudacao {
    public static void main(String[] args) {
        String idioma = "en";
        String saudacao = switch (idioma) {
            case "pt" -> "Olá";
            case "en" -> "Hello";
            case "es" -> "Hola";
            default -> "?";
        };
        System.out.println(saudacao);
    }
}
```

Saída esperada:

```text
Hello
```

> [!NOTE]
> No Java 21, com *pattern matching* (assunto do módulo Java Moderno), o `switch` também aceita qualquer objeto, como `Object` ou `Long`, desde que os `case` usem padrões de tipo, como `case Long l ->`. O primitivo `long` continua fora.

### Quando usar `if` ou `switch`

- Use `switch` para comparar **uma variável** com uma lista de **valores exatos**: dia da semana, opção de menu, código de idioma.
- Use `if` para **faixas** de valores (`nota >= 70`), para condições que envolvem **várias variáveis** e para os tipos que o `switch` não aceita.

## Pratique

**1.** Sem executar, diga o que este trecho imprime com `temperatura = 25`. E com `temperatura = 35`? E com `temperatura = 10`?

```java
if (temperatura > 30) {
    System.out.println("Quente");
} else if (temperatura > 18) {
    System.out.println("Agradável");
} else {
    System.out.println("Frio");
}
```

<details>
<summary>Ver resposta</summary>

Com 25: `Agradável`. Com 35: `Quente` (o primeiro teste já é verdadeiro e os outros não são avaliados). Com 10: `Frio`.

</details>

**2.** O que este `switch` imprime com `opcao = 1`? Como corrigir para imprimir só `Novo jogo`?

```java
switch (opcao) {
    case 1: System.out.println("Novo jogo");
    case 2: System.out.println("Carregar");
    case 3: System.out.println("Sair");
}
```

<details>
<summary>Ver resposta</summary>

Imprime as três linhas, por causa do fall-through. Corrija colocando `break;` no fim de cada `case` ou trocando para a forma com seta:

```java
switch (opcao) {
    case 1 -> System.out.println("Novo jogo");
    case 2 -> System.out.println("Carregar");
    case 3 -> System.out.println("Sair");
}
```

</details>

**3.** Escreva o programa `Ingresso.java`. Ele tem uma variável `int idade`. Até 12 anos, o ingresso custa R$ 10; de 13 a 59, R$ 25; a partir de 60, R$ 12. Com `idade = 65`, a saída deve ser:

```text
Ingresso: R$ 12
```

<details>
<summary>Ver uma pista</summary>

Use `if`, `else if` e `else`. Como são faixas de valores, `switch` não serve. Teste primeiro `idade <= 12`, depois `idade <= 59`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Ingresso {
    public static void main(String[] args) {
        int idade = 65;
        int preco;
        if (idade <= 12) {
            preco = 10;
        } else if (idade <= 59) {
            preco = 25;
        } else {
            preco = 12;
        }
        System.out.println("Ingresso: R$ " + preco);
    }
}
```

Saída esperada:

```text
Ingresso: R$ 12
```

Repare que `preco` foi declarada antes do `if` e recebe valor em todos os caminhos. Por isso, o compilador aceita usá-la no `println`. Teste também com 8 e com 30.

</details>

## Resumo

- `if (condição) { ... }` executa o bloco só quando a condição é `true`. A condição precisa ser `boolean`.
- `else` define o caminho alternativo. Em `if` / `else if` / `else`, só o **primeiro** bloco verdadeiro roda; teste as condições mais exigentes primeiro.
- Cuidado com `=` no lugar de `==`, com `;` depois do `if` e com `if` sem chaves.
- O `switch` compara um valor com vários `case`. Na forma clássica (`:`), sem `break` há **fall-through**.
- O `switch` com seta (`->`, Java 14+) não tem fall-through, aceita vários valores por `case` e pode produzir um valor.
- O `switch` aceita `int`, `byte`, `short`, `char`, `String`, enums e as classes empacotadoras desses tipos, mas não aceita `long`, `float`, `double` nem `boolean`.
