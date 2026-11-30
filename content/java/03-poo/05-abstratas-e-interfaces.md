# Classes abstratas e interfaces

Na aula anterior, a classe `Animal` tinha um método `som()` que devolvia `"..."`. Esse valor não significava nada: só existia porque a classe precisava ter **algum** corpo para o método. E nada impedia alguém de criar um `new Animal("Bicho")`, um animal genérico que não é cachorro, gato nem nenhum bicho concreto.

Nesta aula você vai conhecer duas ferramentas para expressar melhor essas ideias:

- **Classes abstratas**, para bases comuns que não fazem sentido sozinhas.
- **Interfaces**, para contratos do tipo "esta classe sabe fazer tal coisa".

## Classes abstratas

Pense num programa de desenho com retângulos e círculos. Os dois são **formas** e têm uma área. Mas não existe uma "forma qualquer": não dá para calcular a área de uma forma sem saber se é um retângulo ou um círculo.

Uma classe **abstrata**, marcada com `abstract`, representa essa ideia:

- Ela **não pode ser instanciada**: `new Forma(...)` não compila.
- Ela pode ter métodos **abstratos**: declarados sem corpo, terminando em `;`. Eles dizem "toda forma tem uma área", sem dizer como calcular.
- Toda subclasse **concreta** (não abstrata) é obrigada a implementar esses métodos.

```java
public class Desenho {
    public static void main(String[] args) {
        Forma[] formas = { new Retangulo(3, 4), new Circulo(1) };
        for (Forma f : formas) {
            System.out.println(f.descrever());
        }
    }
}

abstract class Forma {
    private String nome;

    Forma(String nome) {
        this.nome = nome;
    }

    abstract double area();

    String descrever() {
        return nome + " com área " + area();
    }
}

class Retangulo extends Forma {
    private double largura;
    private double altura;

    Retangulo(double largura, double altura) {
        super("Retângulo");
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    double area() {
        return largura * altura;
    }
}

class Circulo extends Forma {
    private double raio;

    Circulo(double raio) {
        super("Círculo");
        this.raio = raio;
    }

    @Override
    double area() {
        return 3.14 * raio * raio;
    }
}
```

Saída esperada:

```text
Retângulo com área 12.0
Círculo com área 3.14
```

Repare em três pontos:

1. `abstract double area();` não tem chaves nem corpo. É uma **promessa**: toda forma concreta terá esse método.
2. `descrever()` é um método **concreto** (com corpo) da classe abstrata e chama `area()`, mesmo sem saber como ela é calculada. Na hora de rodar, o polimorfismo chama a versão do objeto real.
3. `Forma` tem atributo e construtor, como qualquer classe. As subclasses chamam esse construtor com `super(...)`. A única coisa proibida é criar uma `Forma` diretamente.

O compilador garante as duas regras. Tentar instanciar a classe abstrata:

```java
public class Instanciar {
    public static void main(String[] args) {
        Forma f = new Forma();
    }
}

abstract class Forma {
    abstract double area();
}
```

```text
Instanciar.java:3: error: Forma is abstract; cannot be instantiated
        Forma f = new Forma();
                  ^
1 error
```

E esquecer de implementar um método abstrato numa subclasse concreta:

```java
public class Esquecido {
    public static void main(String[] args) {
        System.out.println("nunca chega aqui");
    }
}

abstract class Forma {
    abstract double area();
}

class Triangulo extends Forma {
}
```

```text
Esquecido.java:11: error: Triangulo is not abstract and does not override abstract method area() in Forma
class Triangulo extends Forma {
^
1 error
```

A mensagem diz: "`Triangulo` não é abstrata e não sobrescreve o método abstrato `area()` de `Forma`". Para corrigir, implemente `area()` em `Triangulo`, ou marque `Triangulo` também como `abstract`, deixando a obrigação para as subclasses dela.

> [!TIP]
> Repare que a variável pode ser do tipo abstrato: `Forma f = new Retangulo(3, 4);` é permitido. O que não pode é o `new Forma(...)`.

## Interfaces

Algumas capacidades atravessam hierarquias diferentes. Um pato voa e nada; um avião voa, mas não é um animal; um peixe nada. Não faz sentido criar uma superclasse comum para pato, avião e peixe. O que eles compartilham é uma **capacidade**.

Uma **interface** define um **contrato**: uma lista de métodos que uma classe se compromete a ter. Ela diz **o que** a classe sabe fazer, sem dizer **como**. Uma classe assina o contrato com `implements`:

```java
public class Lagoa {
    public static void main(String[] args) {
        Pato pato = new Pato();
        pato.voar();
        pato.nadar();

        Voador[] voadores = { new Pato(), new Aviao() };
        for (Voador v : voadores) {
            v.voar();
        }
    }
}

interface Voador {
    void voar();
}

interface Nadador {
    void nadar();
}

class Pato implements Voador, Nadador {
    @Override
    public void voar() {
        System.out.println("Pato voando");
    }

    @Override
    public void nadar() {
        System.out.println("Pato nadando");
    }
}

class Aviao implements Voador {
    @Override
    public void voar() {
        System.out.println("Avião voando");
    }
}
```

Saída esperada:

```text
Pato voando
Pato nadando
Pato voando
Avião voando
```

O que observar:

- `interface Voador { void voar(); }` declara um método sem corpo. Em interfaces, esses métodos são automaticamente `public` e `abstract`, mesmo sem escrever essas palavras.
- `class Pato implements Voador, Nadador` assina **dois** contratos. Uma classe estende **uma** classe, mas pode implementar **várias** interfaces, separadas por vírgula.
- A interface também serve de **tipo**. O array `Voador[]` guarda um pato e um avião, que não têm nenhuma superclasse em comum além de `Object`. O laço só sabe que todos sabem voar, e isso basta.

Uma classe pode estender uma classe **e** implementar interfaces ao mesmo tempo. O `extends` vem primeiro: `class Pato extends Animal implements Voador, Nadador`.

> [!IMPORTANT]
> Como os métodos da interface são `public`, a implementação na classe também precisa ser `public`. Se você esquecer, escrevendo só `void voar()`, o `javac` acusa `attempting to assign weaker access privileges; was public`, a mesma regra que você viu com o `toString()`. E, se uma classe concreta deixar de implementar algum método da interface, o erro é o mesmo das classes abstratas: `Pato is not abstract and does not override abstract method nadar() in Nadador`.

## O que mais cabe numa interface

Desde o Java 8, as interfaces também podem ter métodos **com corpo**, em situações específicas. Veja tudo o que uma interface pode conter. Alguns itens usam a palavra `static`, cujo significado completo vem na próxima aula; por enquanto, saiba que um membro `static` pertence à interface (ou à classe) e é usado pelo nome dela, sem precisar de um objeto:

```java
public class Recepcao {
    public static void main(String[] args) {
        System.out.println(new Visitante().saudar());
        System.out.println(Saudacao.saudacaoPadrao());
        System.out.println(Saudacao.PREFIXO + "Caio");
    }
}

interface Saudacao {
    String PREFIXO = "Olá, ";

    String nome();

    default String saudar() {
        return PREFIXO + formatar(nome());
    }

    static String saudacaoPadrao() {
        return PREFIXO + "mundo";
    }

    private String formatar(String s) {
        return s.toUpperCase();
    }
}

class Visitante implements Saudacao {
    @Override
    public String nome() {
        return "Ana";
    }
}
```

Saída esperada:

```text
Olá, ANA
Olá, mundo
Olá, Caio
```

| Elemento | Exemplo | Para que serve |
|---|---|---|
| Constante | `String PREFIXO = "Olá, ";` | Um valor fixo. Todo atributo de interface é automaticamente `public static final` |
| Método abstrato | `String nome();` | O contrato: quem implementa é obrigado a escrever |
| Método `default` (Java 8+) | `default String saudar() {...}` | Tem corpo e é **herdado** por quem implementa, que pode usá-lo como está ou sobrescrevê-lo |
| Método `static` (Java 8+) | `static String saudacaoPadrao() {...}` | Pertence à interface e é chamado pelo nome dela: `Saudacao.saudacaoPadrao()` |
| Método `private` (Java 9+) | `private String formatar(...) {...}` | Ajuda os outros métodos da interface; não é visível de fora |

`Visitante` só precisou implementar `nome()`. O método `saudar()` veio pronto da interface, como `default`.

Uma interface **não** tem construtor nem atributos de instância. Ela não guarda estado de cada objeto; quem guarda é a classe que a implementa.

## Classe abstrata ou interface?

| Característica | Classe abstrata | Interface |
|---|---|---|
| Quantas uma classe pode usar | uma (`extends`) | várias (`implements`) |
| Atributos de instância | pode ter | não tem (só constantes) |
| Construtor | pode ter | não tem |
| Métodos com corpo | sim | só `default`, `static` e `private` |
| Ideia | "é um tipo de" (base comum) | "sabe fazer" (capacidade, contrato) |

Uma regra prática:

- Use uma **classe abstrata** quando as subclasses compartilham **estado e código**: atributos, construtor e métodos prontos, como `Forma` com o nome e o `descrever()`.
- Use uma **interface** quando você quer descrever uma **capacidade** que classes sem parentesco podem ter, como `Voador`.

> [!TIP]
> Na dúvida, comece pela interface. Ela não prende a classe a uma hierarquia, e a classe continua livre para estender outra. Boa parte da biblioteca padrão funciona assim: você vai usar interfaces como `List`, `Comparable` e `Runnable` nos próximos módulos.

## Pratique

**1.** Quais destas linhas compilam, considerando a classe abstrata `Forma` e a subclasse concreta `Retangulo` desta aula?

```java
Forma a = new Retangulo(2, 5);   // (a)
Forma b = new Forma("Forma");    // (b)
Retangulo c = new Retangulo(1, 1); // (c)
```

<details>
<summary>Ver resposta</summary>

(a) e (c) compilam. (b) não compila: `Forma is abstract; cannot be instantiated`. Uma variável pode ter o tipo abstrato, mas o objeto precisa ser de uma classe concreta.

</details>

**2.** Verdadeiro ou falso: (a) uma classe pode implementar várias interfaces; (b) uma interface pode ter construtor; (c) um método `default` precisa ser sobrescrito por quem implementa a interface.

<details>
<summary>Ver resposta</summary>

(a) Verdadeiro. (b) Falso. (c) Falso: o método `default` já tem corpo e é herdado; sobrescrevê-lo é opcional.

</details>

**3.** Crie o programa `Pagamentos.java` com a interface `Pagavel`, que declara `double valorAPagar()`. Implemente-a em duas classes: `Boleto` (guarda um valor e devolve esse valor) e `Cartao` (guarda um valor e devolve o valor com 5% de taxa). No `main`, guarde um boleto de 100 e um cartão de 200 num array `Pagavel[]` e mostre o total:

```text
Total: 310.0
```

<details>
<summary>Ver uma pista</summary>

Cada classe tem um atributo `private double valor`, um construtor e o método `public double valorAPagar()`. No `main`, some `p.valorAPagar()` de cada item num laço.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Pagamentos {
    public static void main(String[] args) {
        Pagavel[] contas = { new Boleto(100), new Cartao(200) };
        double total = 0;
        for (Pagavel p : contas) {
            total += p.valorAPagar();
        }
        System.out.println("Total: " + total);
    }
}

interface Pagavel {
    double valorAPagar();
}

class Boleto implements Pagavel {
    private double valor;

    Boleto(double valor) {
        this.valor = valor;
    }

    @Override
    public double valorAPagar() {
        return valor;
    }
}

class Cartao implements Pagavel {
    private double valor;

    Cartao(double valor) {
        this.valor = valor;
    }

    @Override
    public double valorAPagar() {
        return valor * 1.05;
    }
}
```

Saída esperada:

```text
Total: 310.0
```

</details>

## Resumo

- Uma classe `abstract` **não pode ser instanciada** e pode ter métodos abstratos, sem corpo. Ela também pode ter atributos, construtores e métodos concretos.
- Toda subclasse concreta precisa implementar todos os métodos abstratos que recebeu; senão, o código não compila.
- Uma **interface** define um contrato. Uma classe a assina com `implements` e pode implementar **várias**.
- Métodos de interface são `public`; a implementação também precisa ser `public`.
- Interfaces podem ter constantes (`public static final`), métodos abstratos, `default` e `static` (Java 8+) e `private` (Java 9+). Não têm construtor nem atributos de instância.
- Classe abstrata: base comum com estado ("é um tipo de"). Interface: capacidade ("sabe fazer"). Na dúvida, comece pela interface.
