# Encapsulamento

Até agora, qualquer parte do programa podia mexer diretamente nos atributos de um objeto. Isso parece prático, mas abre espaço para dados absurdos. Veja uma conta bancária simples:

```java
public class SemProtecao {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.saldo = 100;
        c.saldo = -5000;
        System.out.println(c.saldo);
    }
}

class Conta {
    double saldo;
}
```

Saída esperada:

```text
-5000.0
```

Nada impediu o saldo de virar −5000. Em um programa grande, com centenas de lugares mexendo em `saldo`, seria impossível garantir que todos respeitam as regras.

**Encapsular** é esconder os atributos dentro da classe e oferecer **métodos** que controlam o acesso a eles. Pense num caixa eletrônico: você não abre o cofre e pega o dinheiro; você pede um saque pela tela, e a máquina confere o saldo antes de liberar. As regras ficam num lugar só, dentro da classe, e o resto do programa só consegue usar a conta do jeito permitido.

## Modificadores de acesso

Java controla quem pode acessar cada atributo, método ou construtor com os **modificadores de acesso**, escritos antes da declaração:

| Modificador | A própria classe | Mesmo pacote | Subclasse em outro pacote | Qualquer classe |
|---|---|---|---|---|
| `private` | sim | não | não | não |
| (nenhum) | sim | sim | não | não |
| `protected` | sim | sim | sim | não |
| `public` | sim | sim | sim | sim |

Do mais fechado ao mais aberto:

- **`private`**: só o código dentro da própria classe acessa.
- **Sem modificador**: qualquer classe do mesmo **pacote** acessa. Esse nível se chama *acesso de pacote*. Foi o que você usou até agora.
- **`protected`**: tudo o que o acesso de pacote permite e, além disso, as **subclasses** em outros pacotes. Subclasses são o assunto da próxima aula.
- **`public`**: qualquer classe, de qualquer lugar, acessa.

> [!NOTE]
> Um **pacote** é um grupo de classes relacionadas, como uma pasta. Você já usou o pacote `java.util`, de onde vem a classe `Arrays`. Os arquivos dos seus exercícios, sem nenhuma declaração `package` no topo, ficam todos no mesmo pacote, chamado *pacote sem nome*. Por isso, até agora, uma classe sempre conseguiu acessar os atributos de outra.

## Atributos privados, métodos públicos

A receita do encapsulamento é:

1. Marque os atributos como `private`.
2. Ofereça métodos `public` para as operações permitidas.
3. Coloque as regras de validação dentro desses métodos.

```java
public class ContaSegura {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.depositar(100);
        c.depositar(-50);
        c.sacar(30);
        c.sacar(500);
        System.out.println("Saldo: " + c.getSaldo());
    }
}

class Conta {
    private double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Depósito inválido: " + valor);
            return;
        }
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para sacar " + valor);
            return;
        }
        saldo -= valor;
    }
}
```

Saída esperada:

```text
Depósito inválido: -50.0
Saldo insuficiente para sacar 500.0
Saldo: 70.0
```

Acompanhe o saldo: começa em 0, recebe 100, recusa o depósito de −50, permite o saque de 30 (fica 70) e recusa o saque de 500.

Repare no `return;` sozinho dentro de `depositar` e `sacar`. Num método `void`, `return;` sem valor **encerra o método na hora**. Ele é usado aqui para sair cedo quando o valor é inválido, sem executar a linha que altera o saldo.

Agora, tente mexer no saldo diretamente, como antes:

```java
public class Tentativa {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.saldo = 1000;
    }
}

class Conta {
    private double saldo;
}
```

```text
Tentativa.java:4: error: saldo has private access in Conta
        c.saldo = 1000;
         ^
1 error
```

A mensagem diz: "`saldo` tem acesso privado em `Conta`". O compilador impede o acesso antes mesmo de o programa rodar. A única forma de alterar o saldo é pelos métodos que a classe oferece, e eles sempre aplicam as regras.

## Getters e setters

Quando faz sentido ler ou alterar um atributo de fora, a convenção do Java (chamada **JavaBeans**) usa métodos com nomes padronizados:

- **getter** (de *get*, obter): `getAtributo()` devolve o valor. Para atributos `boolean`, o nome costuma começar com `is`, como `isAtivo()`.
- **setter** (de *set*, definir): `setAtributo(valor)` altera o valor, de preferência validando antes.

O nome do atributo entra com a **inicial maiúscula**: o atributo `saldo` tem o getter `getSaldo()`; o atributo `idade` tem `getIdade()` e `setIdade(...)`.

```java
public class GettersESetters {
    public static void main(String[] args) {
        Pessoa p = new Pessoa("Ana");
        p.setIdade(-5);
        p.setIdade(20);
        p.setAtiva(true);
        System.out.println(p.getNome() + ", " + p.getIdade() + ", ativa: " + p.isAtiva());
    }
}

class Pessoa {
    private String nome;
    private int idade;
    private boolean ativa;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade < 0) {
            System.out.println("Idade inválida: " + idade);
            return;
        }
        this.idade = idade;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }
}
```

Saída esperada:

```text
Idade inválida: -5
Ana, 20, ativa: true
```

Repare que `nome` tem getter, mas **não** tem setter. Depois de criada, a pessoa não pode trocar de nome por fora da classe. Essa é uma decisão de projeto: você escolhe o que pode ser lido, o que pode ser alterado e com quais regras.

> [!TIP]
> Não crie um setter para cada atributo por hábito. Se um dado não deve mudar depois da criação, receba-o no construtor e ofereça só o getter. E prefira métodos com significado de negócio, como `depositar` e `sacar`, a um `setSaldo` genérico, que permitiria colocar qualquer valor.

## Por que vale a pena

Encapsular dá mais trabalho no começo, mas traz vantagens que aparecem conforme o programa cresce:

- **Os dados ficam sempre válidos.** As regras estão num lugar só e não podem ser contornadas.
- **Fica mais fácil mudar o código.** Se um dia o saldo passar a ser guardado em centavos, num `long`, só a classe `Conta` muda. O resto do programa continua chamando `getSaldo()`, `depositar` e `sacar`.
- **Fica mais fácil achar erros.** Se o saldo estiver errado, o problema está em um dos poucos métodos que o alteram.

A partir de agora, a prática recomendada é: atributos `private`, e métodos `public` só para o que outras classes realmente precisam usar.

## Pratique

**1.** A classe `Termometro` tem `private double temperatura;`. Quais destas linhas, escritas no `main` de outra classe, compilam?

```java
Termometro t = new Termometro();
t.temperatura = 25;                          // (a)
System.out.println(t.getTemperatura());      // (b), supondo que o getter existe
t.setTemperatura(30);                        // (c), supondo que o setter existe
```

<details>
<summary>Ver resposta</summary>

(b) e (c) compilam, porque usam métodos públicos. (a) não compila: `temperatura has private access in Termometro`.

</details>

**2.** Qual é o nome do getter, pela convenção JavaBeans, para cada atributo? (a) `String email`; (b) `boolean aprovado`; (c) `int quantidadeEmEstoque`.

<details>
<summary>Ver resposta</summary>

(a) `getEmail()`; (b) `isAprovado()`; (c) `getQuantidadeEmEstoque()`.

</details>

**3.** Crie o programa `Estoque.java` com uma classe `Produto` que tenha `private String nome` e `private int quantidade`. O construtor recebe o nome e começa com quantidade 0. Ofereça `getNome()`, `getQuantidade()`, `adicionar(int qtd)` (recusa valores menores ou iguais a zero) e `retirar(int qtd)` (recusa se não houver estoque suficiente). No `main`, adicione 10, tente retirar 15, retire 4 e mostre o resultado:

```text
Estoque insuficiente
Caderno: 6
```

<details>
<summary>Ver uma pista</summary>

Siga o modelo da classe `Conta`: cada método confere a regra com um `if`, mostra a mensagem e sai com `return;` quando o valor é inválido.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Estoque {
    public static void main(String[] args) {
        Produto p = new Produto("Caderno");
        p.adicionar(10);
        p.retirar(15);
        p.retirar(4);
        System.out.println(p.getNome() + ": " + p.getQuantidade());
    }
}

class Produto {
    private String nome;
    private int quantidade;

    public Produto(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void adicionar(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida");
            return;
        }
        quantidade += qtd;
    }

    public void retirar(int qtd) {
        if (qtd > quantidade) {
            System.out.println("Estoque insuficiente");
            return;
        }
        quantidade -= qtd;
    }
}
```

Saída esperada:

```text
Estoque insuficiente
Caderno: 6
```

</details>

## Resumo

- **Encapsular** é esconder os atributos (`private`) e expor métodos que controlam o acesso e aplicam as regras.
- Modificadores, do mais fechado ao mais aberto: `private` (só a classe), sem modificador (o pacote), `protected` (pacote e subclasses) e `public` (todos).
- Acessar um atributo `private` de fora da classe é erro de compilação: `has private access`.
- Pela convenção JavaBeans, `getX()` lê, `setX(valor)` altera e, para `boolean`, o getter costuma ser `isX()`.
- `return;` sem valor encerra um método `void`.
- Crie setters só quando fizer sentido. Dados que não mudam entram pelo construtor e têm só getter.
