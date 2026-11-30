# try-with-resources

Alguns objetos usam algo do sistema operacional enquanto existem: um arquivo aberto, uma conexão com um banco de dados, uma conexão de rede. Esses objetos se chamam **recursos**, e eles precisam ser **fechados** depois do uso, para devolver o que pegaram emprestado. Um arquivo que fica aberto pode ficar bloqueado para outros programas; conexões esquecidas abertas podem esgotar o limite do banco de dados.

Nesta aula você vai aprender o **try-with-resources**, a forma recomendada de usar recursos em Java: ele fecha tudo automaticamente, mesmo quando acontece uma exceção.

## O problema: fechar com `finally`

Com o que você já sabe, a forma segura de fechar um recurso é usar `finally`, que roda sempre. Veja como fica a leitura da primeira linha de um arquivo com `Scanner`, uma classe que lê texto de várias fontes (você vai usá-la para ler o teclado no próximo módulo):

```java
Scanner sc = null;
try {
    sc = new Scanner(Path.of("dados.txt"));
    System.out.println(sc.nextLine());
} catch (IOException e) {
    System.out.println("Erro ao ler: " + e.getMessage());
} finally {
    if (sc != null) {
        sc.close();
    }
}
```

Funciona, mas tem vários incômodos:

- A variável precisa ser declarada **fora** do `try`, para o `finally` enxergá-la, e começar com `null`.
- O `finally` precisa conferir se a variável não é `null`, porque a criação do recurso pode ter falhado.
- Com dois ou três recursos, o código cresce rápido, e é fácil esquecer de fechar algum.

## A solução: try-with-resources (Java 7+)

No try-with-resources, você cria o recurso **entre parênteses**, logo depois do `try`. Ao sair do bloco, por qualquer motivo, o Java fecha o recurso sozinho:

```java
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class PrimeiraLinha {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(Path.of("dados.txt"))) {
            System.out.println(sc.nextLine());
        } catch (IOException e) {
            System.out.println("Erro ao ler: " + e.getMessage());
        }
    }
}
```

Se não houver um arquivo `dados.txt` na pasta, a saída esperada é:

```text
Erro ao ler: dados.txt
```

Crie um arquivo `dados.txt` com algumas linhas de texto e execute de novo: a primeira linha do arquivo aparece.

Compare com a versão anterior: sem variável declarada fora, sem `null`, sem `finally`. O `Scanner` é fechado automaticamente ao fim do bloco, tenha a leitura dado certo ou não. A variável `sc` só existe dentro do `try`.

## Como funciona

O try-with-resources aceita qualquer objeto de uma classe que implemente a interface **`AutoCloseable`** (ou `Closeable`, do pacote `java.io`, que a estende). Essa interface tem um único método, `close()`, e é ele que o Java chama ao sair do bloco. `Scanner`, as classes de arquivo e as conexões de banco de dados implementam essa interface.

Você também pode implementá-la nas suas classes. Com mensagens em cada etapa, fica fácil ver a ordem em que tudo acontece:

```java
public class Recursos {
    public static void main(String[] args) {
        try (Recurso a = new Recurso("A"); Recurso b = new Recurso("B")) {
            System.out.println("usando");
        }
    }
}

class Recurso implements AutoCloseable {
    private final String nome;

    Recurso(String nome) {
        this.nome = nome;
        System.out.println("abrindo " + nome);
    }

    @Override
    public void close() {
        System.out.println("fechando " + nome);
    }
}
```

Saída esperada:

```text
abrindo A
abrindo B
usando
fechando B
fechando A
```

- Vários recursos ficam nos mesmos parênteses, separados por `;`.
- Eles são abertos na ordem em que aparecem e **fechados na ordem inversa**: o último aberto é o primeiro fechado. Pense numa pilha de pratos: o último colocado é o primeiro a sair. Isso importa quando um recurso depende de outro: o que depende é fechado antes daquele de que depende.
- Repare que este `try` não tem `catch`. O try-with-resources pode aparecer sozinho, quando nem o bloco nem o `close()` lançam exceções checked. Por isso, o `close()` desta aula não tem `throws`. A interface `AutoCloseable` declara `close() throws Exception`, e muitos editores geram o método com esse `throws`; se você mantiver, o compilador vai exigir um `catch (Exception e)` ou um `throws` no método que usa o recurso.

## Com exceção dentro do bloco

O `close()` é chamado **mesmo se o bloco lançar uma exceção**. Se houver `catch` ou `finally`, eles rodam **depois** do fechamento:

```java
public class ComExcecao {
    public static void main(String[] args) {
        try (Recurso r = new Recurso("R")) {
            System.out.println("usando");
            throw new IllegalStateException("falhou");
        } catch (IllegalStateException e) {
            System.out.println("tratando: " + e.getMessage());
        } finally {
            System.out.println("finally");
        }
    }
}

class Recurso implements AutoCloseable {
    private final String nome;

    Recurso(String nome) {
        this.nome = nome;
        System.out.println("abrindo " + nome);
    }

    @Override
    public void close() {
        System.out.println("fechando " + nome);
    }
}
```

Saída esperada:

```text
abrindo R
usando
fechando R
tratando: falhou
finally
```

Quando a exceção é lançada, o Java primeiro fecha o recurso e só depois procura o `catch`. Assim, quando o tratamento começa, o recurso já está liberado.

## Recurso criado antes do `try` (Java 9+)

Desde o Java 9, um recurso criado antes do `try` pode ir direto nos parênteses, pelo nome da variável. A condição é que a variável nunca receba outro valor depois de criada (ela precisa ser `final` ou, como se diz, *efetivamente final*):

```java
public class Java9 {
    public static void main(String[] args) {
        Recurso r = new Recurso("R");
        try (r) {
            System.out.println("usando");
        }
    }
}

class Recurso implements AutoCloseable {
    private final String nome;

    Recurso(String nome) {
        this.nome = nome;
        System.out.println("abrindo " + nome);
    }

    @Override
    public void close() {
        System.out.println("fechando " + nome);
    }
}
```

Saída esperada:

```text
abrindo R
usando
fechando R
```

> [!TIP]
> Sempre que criar um objeto que implementa `AutoCloseable`, como um `Scanner` sobre um arquivo, use try-with-resources. É mais curto, mais seguro e evita esquecer o `close()`.

## Pratique

**1.** `Recurso` é a classe desta aula. Sem executar, diga o que este trecho imprime:

```java
try (Recurso x = new Recurso("X"); Recurso y = new Recurso("Y")) {
    System.out.println("1");
}
System.out.println("2");
```

<details>
<summary>Ver resposta</summary>

```text
abrindo X
abrindo Y
1
fechando Y
fechando X
2
```

Os recursos são fechados na ordem inversa da abertura, ao sair do bloco. Só depois o `2` é impresso.

</details>

**2.** Verdadeiro ou falso: (a) qualquer objeto pode ser usado nos parênteses do try-with-resources; (b) se o bloco lançar uma exceção, o recurso não é fechado; (c) o `catch` roda depois que o recurso é fechado.

<details>
<summary>Ver resposta</summary>

(a) Falso: só objetos de classes que implementam `AutoCloseable`. (b) Falso: o recurso é fechado em qualquer caso. (c) Verdadeiro.

</details>

**3.** Crie o programa `Conexoes.java` com uma classe `Conexao` que implemente `AutoCloseable`, mostre `"conectado a " + servidor` no construtor e `"desconectado de " + servidor` no `close()`, e tenha um método `void enviar(String msg)` que mostre `"enviando: " + msg`. No `main`, use uma conexão com o servidor `"api"` num try-with-resources e envie `"olá"`:

```text
conectado a api
enviando: olá
desconectado de api
```

<details>
<summary>Ver uma pista</summary>

Siga o modelo da classe `Recurso`. O método `close()` precisa ser `public`, porque implementa um método de interface, e não deve ter `throws Exception`; senão, o `main` precisaria de um `catch`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Conexoes {
    public static void main(String[] args) {
        try (Conexao c = new Conexao("api")) {
            c.enviar("olá");
        }
    }
}

class Conexao implements AutoCloseable {
    private final String servidor;

    Conexao(String servidor) {
        this.servidor = servidor;
        System.out.println("conectado a " + servidor);
    }

    void enviar(String msg) {
        System.out.println("enviando: " + msg);
    }

    @Override
    public void close() {
        System.out.println("desconectado de " + servidor);
    }
}
```

Saída esperada:

```text
conectado a api
enviando: olá
desconectado de api
```

</details>

## Resumo

- **Recursos** (arquivos, conexões, `Scanner` sobre arquivos) precisam ser fechados depois do uso.
- O **try-with-resources** (Java 7+) cria os recursos entre parênteses e chama `close()` automaticamente ao sair do bloco, mesmo se houver exceção.
- Serve qualquer classe que implemente `AutoCloseable` (ou `Closeable`, que a estende).
- Vários recursos são separados por `;` e fechados na **ordem inversa** da abertura.
- `catch` e `finally`, se houver, rodam **depois** do fechamento.
- Desde o Java 9, uma variável efetivamente final criada antes pode ir nos parênteses: `try (r) { ... }`.
