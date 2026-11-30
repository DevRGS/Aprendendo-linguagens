# Records

Muitas classes existem só para **carregar dados**: um ponto com coordenadas, um produto com nome e preço, uma resposta com código e mensagem. Para cada uma delas, fazer a classe do jeito certo dá bastante trabalho. Veja tudo o que uma simples classe `Ponto`, com `x` e `y`, precisa para ser imutável, comparável com `equals`, usável num `HashSet` e legível no `println`:

```java
import java.util.Objects;

final class Ponto {
    private final int x;
    private final int y;

    Ponto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    int x() { return x; }
    int y() { return y; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Ponto)) {
            return false;
        }
        Ponto p = (Ponto) o;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "Ponto[x=" + x + ", y=" + y + "]";
    }
}
```

São mais de 30 linhas para dizer "um ponto tem `x` e `y`". Um **record** (Java 16+) diz o mesmo em uma linha:

```java
record Ponto(int x, int y) {}
```

## Usando um record

```java
public class Pontos {
    public static void main(String[] args) {
        Ponto p = new Ponto(3, 4);
        System.out.println(p.x());
        System.out.println(p.y());
        System.out.println(p);
        System.out.println(p.equals(new Ponto(3, 4)));
        System.out.println(p == new Ponto(3, 4));
    }
}

record Ponto(int x, int y) {}
```

Saída esperada:

```text
3
4
Ponto[x=3, y=4]
true
false
```

A declaração `record Ponto(int x, int y) {}` lista os **componentes** do record entre parênteses. A partir dela, o compilador gera automaticamente:

- **Um atributo `private final` para cada componente.** O record é **imutável**.
- **Um construtor com todos os componentes**, na ordem em que foram declarados: `new Ponto(3, 4)`.
- **Um método de acesso para cada componente, com o mesmo nome dele:** `x()` e `y()`. Repare: não é `getX()`, como na convenção JavaBeans.
- **`equals` e `hashCode`** que comparam os **valores** dos componentes. Por isso, `p.equals(new Ponto(3, 4))` é `true`. O `==` continua comparando referências e dá `false`.
- **Um `toString` legível**, no formato `Ponto[x=3, y=4]`.

## Imutável

Os componentes viram atributos `private final`. Não há setters, e não é possível alterar um componente depois da criação:

```java
public class Imutavel {
    public static void main(String[] args) {
        Ponto p = new Ponto(3, 4);
        p.x = 10;
    }
}

record Ponto(int x, int y) {}
```

```text
Imutavel.java:4: error: x has private access in Ponto
        p.x = 10;
         ^
1 error
```

Para "mudar" um ponto, crie outro com os valores novos: `Ponto movido = new Ponto(10, p.y());`. Como você viu com as Strings, objetos imutáveis são seguros para compartilhar: ninguém consegue alterá-los por baixo dos panos.

## Records em coleções

Como o record já vem com `equals` e `hashCode` baseados nos valores, ele funciona corretamente em `HashSet` e como chave de `HashMap`, sem nenhum código extra. Lembre da aula de conjuntos, em que uma classe comum precisou sobrescrever os dois métodos para isso funcionar:

```java
import java.util.*;

public class RecordsEmColecoes {
    public static void main(String[] args) {
        Set<Ponto> pontos = new HashSet<>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(5, 5));
        System.out.println(pontos.size());

        Map<Ponto, String> nomes = new HashMap<>();
        nomes.put(new Ponto(0, 0), "origem");
        System.out.println(nomes.get(new Ponto(0, 0)));
    }
}

record Ponto(int x, int y) {}
```

Saída esperada:

```text
2
origem
```

## Validando no construtor compacto

E se um componente não puder receber qualquer valor? Uma idade negativa, por exemplo, não faz sentido. Records permitem um **construtor compacto**: um construtor sem a lista de parâmetros, que roda **antes** de os valores serem guardados nos atributos. É o lugar certo para validar:

```java
public class Idades {
    public static void main(String[] args) {
        Idade a = new Idade(30);
        System.out.println(a);
        Idade b = new Idade(-1);
        System.out.println(b);
    }
}

record Idade(int valor) {
    Idade {
        if (valor < 0) {
            throw new IllegalArgumentException("idade negativa: " + valor);
        }
    }
}
```

```text
Idade[valor=30]
Exception in thread "main" java.lang.IllegalArgumentException: idade negativa: -1
	at Idade.<init>(Idades.java:13)
	at Idades.main(Idades.java:5)
```

- `Idade { ... }` é o construtor compacto. Ele não repete `(int valor)`: os parâmetros já são os componentes do record, e você pode usá-los pelo nome, como `valor`.
- Depois que o construtor compacto termina, os valores são guardados nos atributos automaticamente. Você não escreve `this.valor = valor`.
- Se a validação lança uma exceção, o objeto nem chega a ser criado. Por isso, `b` nunca existiu, e o segundo `println` não rodou.
- No stack trace, `<init>` é o nome que o Java usa internamente para construtores.

## Métodos e interfaces

Um record pode ter métodos, inclusive `static`, e pode implementar interfaces, como uma classe comum:

```java
public class Formas {
    public static void main(String[] args) {
        Retangulo r = new Retangulo(2, 3);
        System.out.println(r.area());
        System.out.println(Retangulo.quadrado(4));
    }
}

record Retangulo(double largura, double altura) {
    double area() {
        return largura * altura;
    }

    static Retangulo quadrado(double lado) {
        return new Retangulo(lado, lado);
    }
}
```

Saída esperada:

```text
6.0
Retangulo[largura=4.0, altura=4.0]
```

Dentro do record, os componentes podem ser usados pelo nome, como `largura` e `altura` em `area()`.

> [!NOTE]
> Um record tem duas restrições. Ele não pode estender outra classe, porque já estende `java.lang.Record` automaticamente. E não pode declarar atributos de instância além dos componentes: um `int z;` no corpo dá `field declaration must be static`. Atributos `static`, como constantes, são permitidos.

## Quando usar record

Use um record quando a classe é, essencialmente, um **conjunto de dados imutáveis**: coordenadas, datas, valores de configuração, o resultado de uma busca, os dados de um formulário. Se a classe precisa mudar de estado ao longo do tempo, como uma conta bancária com saques e depósitos, ou precisa estender outra classe, use uma classe comum.

## Pratique

**1.** Com `record Produto(String nome, double preco) {}`, quais destas linhas compilam?

```java
Produto p = new Produto("Caneta", 2.5);  // (a)
System.out.println(p.nome());            // (b)
System.out.println(p.getNome());         // (c)
p.preco = 3.0;                           // (d)
Produto q = new Produto("Caneta");       // (e)
```

<details>
<summary>Ver resposta</summary>

(a) e (b) compilam. (c) não, porque o método de acesso se chama `nome()`, sem `get`. (d) não, porque o atributo é `private final`. (e) não, porque o construtor gerado exige os dois componentes.

</details>

**2.** Sem executar, diga o que este trecho imprime, com o record `Ponto` desta aula:

```java
Ponto a = new Ponto(1, 1);
Ponto b = new Ponto(1, 1);
System.out.println(a.equals(b) + " " + (a == b) + " " + a);
```

<details>
<summary>Ver resposta</summary>

```text
true false Ponto[x=1, y=1]
```

</details>

**3.** Crie o programa `Temperaturas.java` com um record `Temperatura(double celsius)` que recuse valores abaixo de -273.15 (o zero absoluto) com `IllegalArgumentException` e tenha um método `double fahrenheit()`, que devolve `celsius * 9 / 5 + 32`. No `main`, mostre a temperatura de 25 graus em Fahrenheit e tente criar uma de -300, tratando a exceção:

```text
77.0
Erro: abaixo do zero absoluto
```

<details>
<summary>Ver uma pista</summary>

A validação fica num construtor compacto: `Temperatura { if (celsius < -273.15) { throw ... } }`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Temperaturas {
    public static void main(String[] args) {
        System.out.println(new Temperatura(25).fahrenheit());
        try {
            new Temperatura(-300);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

record Temperatura(double celsius) {
    Temperatura {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("abaixo do zero absoluto");
        }
    }

    double fahrenheit() {
        return celsius * 9 / 5 + 32;
    }
}
```

Saída esperada:

```text
77.0
Erro: abaixo do zero absoluto
```

</details>

## Resumo

- Um **record** (Java 16+) declara uma classe de dados numa linha: `record Ponto(int x, int y) {}`.
- O compilador gera os atributos `private final`, o construtor com todos os componentes, os métodos de acesso com o nome de cada componente (`p.x()`, não `getX()`), `equals`, `hashCode` e `toString`.
- Records são **imutáveis**. Para "mudar", crie outro objeto.
- Com `equals` e `hashCode` prontos, records funcionam em `HashSet` e como chaves de `HashMap`.
- O **construtor compacto** (`Idade { ... }`) roda antes de os valores serem guardados e é o lugar de validar.
- Records podem ter métodos (inclusive `static`) e implementar interfaces, mas não estendem classes nem têm atributos de instância extras.
