# Herança e polimorfismo

Imagine um sistema para um pet shop, com classes `Cachorro`, `Gato` e `Passaro`. Todas têm um nome, todas sabem se apresentar e todas emitem um som, mas cada uma emite um som diferente. Escrever o atributo `nome` e o método de apresentação três vezes seria repetitivo, e uma correção teria de ser feita em três lugares.

Nesta aula você vai aprender dois conceitos ligados:

- **Herança:** colocar o que é comum numa classe-base e fazer as outras classes **herdarem** dela.
- **Polimorfismo:** tratar objetos de classes diferentes pelo tipo da classe-base, deixando cada um responder do seu jeito.

## Herança com `extends`

Quando uma classe **estende** outra, ela recebe os atributos e os métodos da outra e pode acrescentar os seus. Os nomes usados são:

- **Superclasse** (ou classe-mãe): a classe mais geral, que é estendida. Aqui, `Animal`.
- **Subclasse** (ou classe-filha): a classe mais específica, que estende. Aqui, `Cachorro`.

A relação se lê como "é um": um cachorro **é um** animal. Se a frase "X é um Y" não faz sentido, herança provavelmente não é a ferramenta certa.

```java
public class PetShop {
    public static void main(String[] args) {
        Cachorro rex = new Cachorro("Rex");
        System.out.println(rex.apresentar());
        rex.buscarBolinha();
    }
}

class Animal {
    protected String nome;

    Animal(String nome) {
        this.nome = nome;
    }

    String som() {
        return "...";
    }

    String apresentar() {
        return nome + " faz " + som();
    }
}

class Cachorro extends Animal {
    Cachorro(String nome) {
        super(nome);
    }

    @Override
    String som() {
        return "Au";
    }

    void buscarBolinha() {
        System.out.println(nome + " foi buscar a bolinha!");
    }
}
```

Saída esperada:

```text
Rex faz Au
Rex foi buscar a bolinha!
```

O que aconteceu:

- `class Cachorro extends Animal` faz `Cachorro` herdar de `Animal`. A classe `Cachorro` não declara `nome` nem `apresentar()`, mas tem os dois, porque os herdou.
- `Cachorro` **substitui** o método `som()` por uma versão própria, que devolve `"Au"`. Isso se chama **sobrescrita** e é explicado mais abaixo.
- `Cachorro` **acrescenta** um método que `Animal` não tem: `buscarBolinha()`.
- Quando `apresentar()`, escrito em `Animal`, chama `som()`, é a versão de `Cachorro` que roda, porque o objeto é um cachorro. Por isso a saída é `Rex faz Au`, e não `Rex faz ...`.

O atributo `nome` é `protected`. Assim, ele fica escondido de classes quaisquer de outros pacotes, mas as subclasses, como `Cachorro`, podem usá-lo diretamente, como em `buscarBolinha()`.

### O que é herdado

- A subclasse herda os atributos e os métodos da superclasse que **não são `private`**. Membros `private` continuam existindo dentro do objeto, mas só o código da própria superclasse pode acessá-los.
- **Construtores não são herdados.** Cada subclasse declara os seus.
- Em Java, uma classe estende **uma única** classe. Escrever `class C extends A, B` não compila. Você vai ver na próxima aula como uma classe pode assumir vários "contratos" usando interfaces.

### `Object`: a superclasse de todas

Uma classe que não estende nenhuma outra estende, sem você escrever nada, a classe `Object`, da biblioteca padrão. Por isso, todo objeto em Java tem alguns métodos prontos, como `toString()`, que você conheceu na aula de classes e objetos.

```text
         Object
           │
         Animal
         /    \
   Cachorro   Gato
```

## `super`: falando com a superclasse

### Chamando o construtor da superclasse

Como construtores não são herdados, a subclasse precisa garantir que a parte "animal" do objeto também seja inicializada. Ela faz isso chamando o construtor da superclasse com `super(...)`:

```java
Cachorro(String nome) {
    super(nome);    // executa o construtor de Animal, que guarda o nome
}
```

Regras importantes:

- No Java 21, `super(...)` precisa ser a **primeira instrução** do construtor, assim como `this(...)`.
- Se você não escrever `super(...)`, o compilador coloca automaticamente `super()`, sem argumentos.
- Se a superclasse **não** tem construtor sem parâmetros, como `Animal`, esse `super()` automático não encontra construtor correspondente, e o código não compila. Nesse caso, a subclasse **precisa** chamar `super(...)` com os argumentos certos. O erro é o mesmo da aula anterior: `constructor Animal in class Animal cannot be applied to given types`.

Como o construtor da superclasse roda primeiro, um objeto é construído "de cima para baixo":

```java
public class Ordem {
    public static void main(String[] args) {
        new C();
        System.out.println();
    }
}

class A {
    A() { System.out.print("A"); }
}

class B extends A {
    B() { System.out.print("B"); }
}

class C extends B {
    C() { System.out.print("C"); }
}
```

Saída esperada:

```text
ABC
```

O construtor de `C` começa com um `super()` invisível, que chama o de `B`, que começa com outro `super()` invisível, que chama o de `A`. O `A` imprime primeiro, depois o `B`, por último o `C`.

## Sobrescrita e `@Override`

**Sobrescrever** (*override*) é redefinir, na subclasse, um método herdado: **mesmo nome, mesmos parâmetros**, comportamento novo. Foi o que `Cachorro` fez com `som()`.

A anotação `@Override`, escrita acima do método, é opcional, mas muito recomendada. Ela diz ao compilador: "este método deve sobrescrever um método herdado; confira para mim". Se você errar o nome, ele avisa:

```java
public class ErroOverride {
    public static void main(String[] args) {
        System.out.println(new Cachorro().som());
    }
}

class Animal {
    String som() {
        return "...";
    }
}

class Cachorro extends Animal {
    @Override
    String Som() {
        return "Au";
    }
}
```

```text
ErroOverride.java:14: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

`Som()`, com S maiúsculo, é um nome diferente de `som()`. Sem o `@Override`, o código compilaria, `Som()` seria um método novo que ninguém chama, e o programa imprimiria `...` sem nenhum aviso. Com a anotação, o engano vira um erro de compilação, fácil de achar.

### Sobrescrevendo o `toString()`

O `toString()` herdado de `Object` produz textos como `Gato@4b9e255`. Sobrescrevê-lo permite que `println` mostre algo útil:

```java
public class ToStringProprio {
    public static void main(String[] args) {
        Gato mimi = new Gato("Mimi");
        System.out.println(mimi);
        System.out.println("Meu gato: " + mimi);
    }
}

class Gato {
    private String nome;

    Gato(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Gato " + nome;
    }
}
```

Saída esperada:

```text
Gato Mimi
Meu gato: Gato Mimi
```

O `toString()` é chamado automaticamente tanto pelo `println` quanto pela concatenação com `+`.

> [!NOTE]
> O `toString()` de `Object` é `public`, então a versão sobrescrita também precisa ser `public`. Ao sobrescrever, não dá para diminuir o acesso. Sem o `public`, o `javac` acusa `attempting to assign weaker access privileges; was public` ("tentando atribuir privilégios de acesso mais fracos; era public").

### Reaproveitando a versão da superclasse: `super.metodo()`

Às vezes, a subclasse quer **complementar** o método herdado, e não substituí-lo por completo. `super.metodo()` chama a versão da superclasse:

```java
public class SuperMetodo {
    public static void main(String[] args) {
        System.out.println(new Cachorro().som());
        System.out.println(new Filhote().som());
    }
}

class Cachorro {
    String som() {
        return "Au";
    }
}

class Filhote extends Cachorro {
    @Override
    String som() {
        return super.som() + " (fininho)";
    }
}
```

Saída esperada:

```text
Au
Au (fininho)
```

## Sobrecarga não é sobrescrita

Os nomes são parecidos, mas os conceitos são diferentes:

| | Sobrecarga (*overload*) | Sobrescrita (*override*) |
|---|---|---|
| Onde | na mesma classe (ou herdados) | numa subclasse |
| Nome | o mesmo | o mesmo |
| Parâmetros | **diferentes** | **iguais** |
| Quem escolhe a versão | o compilador, pelos argumentos | o objeto real, durante a execução |

Você já viu sobrecarga nos construtores. Ela também vale para métodos:

```java
public class Sobrecarga {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println(calc.somar(1, 2));
        System.out.println(calc.somar(1.5, 2));
        System.out.println(calc.somar(1, 2, 3));
    }
}

class Calculadora {
    int somar(int a, int b) {
        return a + b;
    }

    double somar(double a, double b) {
        return a + b;
    }

    int somar(int a, int b, int c) {
        return a + b + c;
    }
}
```

Saída esperada:

```text
3
3.5
6
```

O compilador escolhe a versão pela lista de argumentos. Em `somar(1.5, 2)`, há um `double`, então só a versão com `double` serve; o `2` é convertido automaticamente para `2.0`.

## Polimorfismo

Uma variável do tipo da superclasse pode guardar um objeto de **qualquer subclasse**. Faz sentido: se todo cachorro é um animal, uma variável `Animal` pode apontar para um cachorro.

```java
Animal a = new Cachorro("Rex");
```

E, na hora de chamar um método sobrescrito, quem decide qual versão roda é o **objeto real**, não o tipo da variável. Isso se chama **polimorfismo** (do grego, "muitas formas"): a mesma chamada, `a.som()`, produz resultados diferentes conforme o objeto.

```java
public class Polimorfismo {
    public static void main(String[] args) {
        Animal[] animais = {
            new Cachorro("Rex"),
            new Gato("Mimi"),
            new Animal("Bicho")
        };
        for (Animal a : animais) {
            System.out.println(a.apresentar());
        }
    }
}

class Animal {
    protected String nome;

    Animal(String nome) {
        this.nome = nome;
    }

    String som() {
        return "...";
    }

    String apresentar() {
        return nome + " faz " + som();
    }
}

class Cachorro extends Animal {
    Cachorro(String nome) {
        super(nome);
    }

    @Override
    String som() {
        return "Au";
    }
}

class Gato extends Animal {
    Gato(String nome) {
        super(nome);
    }

    @Override
    String som() {
        return "Miau";
    }
}
```

Saída esperada:

```text
Rex faz Au
Mimi faz Miau
Bicho faz ...
```

O array é do tipo `Animal[]`, e o laço trata todos como `Animal`. Mesmo assim, cada objeto responde com o seu próprio som. A grande vantagem: se amanhã surgir uma classe `Vaca extends Animal`, o laço continua funcionando sem nenhuma alteração. O código que usa `Animal` não precisa conhecer cada subclasse.

### O tipo da variável limita o que você pode chamar

Pela variável `Animal a`, o compilador só deixa chamar o que **`Animal` declara**. Mesmo que o objeto seja um cachorro, `a.buscarBolinha()` não compila, porque `Animal` não tem esse método:

```text
error: cannot find symbol
  symbol:   method buscarBolinha()
  location: variable a of type Animal
```

O compilador olha para o tipo da variável, porque não tem como saber, antes de o programa rodar, qual objeto ela vai guardar.

### `instanceof` e cast

Para usar algo que só a subclasse tem, converta a referência com um **cast**, de preferência depois de conferir o tipo do objeto com `instanceof`:

```java
public class Conversao {
    public static void main(String[] args) {
        Animal[] animais = { new Cachorro("Rex"), new Gato("Mimi") };
        for (Animal a : animais) {
            if (a instanceof Cachorro) {
                Cachorro c = (Cachorro) a;
                c.buscarBolinha();
            } else {
                System.out.println(a.nome + " não busca bolinha.");
            }
        }
    }
}

class Animal {
    protected String nome;

    Animal(String nome) {
        this.nome = nome;
    }
}

class Cachorro extends Animal {
    Cachorro(String nome) {
        super(nome);
    }

    void buscarBolinha() {
        System.out.println(nome + " foi buscar a bolinha!");
    }
}

class Gato extends Animal {
    Gato(String nome) {
        super(nome);
    }
}
```

Saída esperada:

```text
Rex foi buscar a bolinha!
Mimi não busca bolinha.
```

- `a instanceof Cachorro` devolve `true` se o objeto guardado em `a` for um `Cachorro` (ou de uma subclasse de `Cachorro`).
- `(Cachorro) a` converte a referência para o tipo `Cachorro`. O objeto não muda; muda só o tipo pelo qual você o enxerga, e agora `buscarBolinha()` fica disponível.

> [!CAUTION]
> Se você fizer o cast sem conferir, e o objeto não for mesmo um `Cachorro`, o programa para com `ClassCastException`. A mensagem começa com `class Gato cannot be cast to class Cachorro`. Por isso, confira com `instanceof` antes. No módulo Java Moderno, você vai ver um jeito mais curto de escrever esse `if` (Java 16+).

## Pratique

**1.** Sem executar, diga o que este programa mostra:

```java
public class Teste {
    public static void main(String[] args) {
        Veiculo v = new Moto();
        System.out.println(v.rodas() + " " + v.descricao());
    }
}

class Veiculo {
    int rodas() {
        return 4;
    }

    String descricao() {
        return "Veículo com " + rodas() + " rodas";
    }
}

class Moto extends Veiculo {
    @Override
    int rodas() {
        return 2;
    }
}
```

<details>
<summary>Ver resposta</summary>

```text
2 Veículo com 2 rodas
```

O objeto é uma `Moto`, então `rodas()` usa a versão de `Moto` nas duas chamadas, inclusive na que acontece dentro de `descricao()`, um método herdado de `Veiculo`.

</details>

**2.** Classifique cada par como sobrecarga ou sobrescrita: (a) `void imprimir(String s)` e `void imprimir(int n)` na mesma classe; (b) `String som()` em `Animal` e `String som()` em `Gato extends Animal`.

<details>
<summary>Ver resposta</summary>

(a) Sobrecarga: mesmo nome, parâmetros diferentes. (b) Sobrescrita: a subclasse redefine o método herdado, com o mesmo nome e os mesmos parâmetros.

</details>

**3.** Crie o programa `Funcionarios.java`. A classe `Funcionario` tem `protected String nome`, `protected double salario`, um construtor que recebe os dois e um método `double bonus()` que devolve 10% do salário. A classe `Gerente extends Funcionario` sobrescreve `bonus()` para devolver 20%. No `main`, guarde um funcionário (Ana, 3000) e um gerente (Caio, 5000) num array `Funcionario[]` e mostre o bônus de cada um:

```text
Ana: 300.0
Caio: 1000.0
```

<details>
<summary>Ver uma pista</summary>

O construtor de `Gerente` só precisa repassar os dados: `super(nome, salario);`. No laço, chame `f.bonus()`; o polimorfismo escolhe a versão certa.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Funcionarios {
    public static void main(String[] args) {
        Funcionario[] equipe = {
            new Funcionario("Ana", 3000),
            new Gerente("Caio", 5000)
        };
        for (Funcionario f : equipe) {
            System.out.println(f.nome + ": " + f.bonus());
        }
    }
}

class Funcionario {
    protected String nome;
    protected double salario;

    Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    double bonus() {
        return salario * 0.10;
    }
}

class Gerente extends Funcionario {
    Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    double bonus() {
        return salario * 0.20;
    }
}
```

Saída esperada:

```text
Ana: 300.0
Caio: 1000.0
```

</details>

## Resumo

- `class B extends A` faz `B` herdar os atributos e os métodos não `private` de `A`. Construtores não são herdados.
- Uma classe estende **uma única** classe. Sem `extends`, ela estende `Object`.
- `super(...)` chama o construtor da superclasse e, no Java 21, precisa ser a primeira instrução. Sem ele, o compilador coloca `super()`. A construção vai de cima para baixo.
- **Sobrescrita**: a subclasse redefine um método com o mesmo nome e os mesmos parâmetros. `@Override` pede ao compilador que confira.
- `super.metodo()` chama a versão da superclasse.
- **Sobrecarga**: mesmo nome, parâmetros diferentes; o compilador escolhe pelos argumentos.
- **Polimorfismo**: uma variável da superclasse guarda objetos das subclasses, e o método executado é o do **objeto real**.
- Pela variável, só dá para chamar o que o tipo dela declara. Use `instanceof` antes de um cast; um cast errado lança `ClassCastException`.
