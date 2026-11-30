# Seu primeiro programa

Chegou a hora de escrever, compilar e executar um programa Java de verdade. Ele só mostra uma mensagem na tela, mas passa pelas mesmas etapas de qualquer programa grande. Nesta aula você também vai entender o papel de cada palavra do código e aprender a ler as mensagens de erro do compilador.

## 1. Crie o arquivo

Dentro da pasta `java-estudos`, criada na aula anterior, crie um arquivo chamado **`Ola.java`**. Atenção às maiúsculas: é `Ola`, com **O** maiúsculo. Digite este conteúdo e salve:

```java
public class Ola {
    public static void main(String[] args) {
        System.out.println("Olá!");
    }
}
```

> [!TIP]
> Digite o código em vez de copiar e colar, pelo menos nos primeiros programas. Digitar treina os olhos para perceber detalhes como chaves, parênteses e ponto e vírgula, que são a fonte da maioria dos erros no começo.

## 2. Entenda o código

Um programa Java é organizado em blocos, um dentro do outro. Cada bloco começa com `{` e termina com `}`:

```text
public class Ola {                               ← começa a classe Ola
    public static void main(String[] args) {     ← começa o método main
        System.out.println("Olá!");              ← uma instrução
    }                                            ← termina o método main
}                                                ← termina a classe Ola
```

Pense numa caixa (a classe) que guarda uma lista de tarefas (o método), e essa lista tem um passo (a instrução). Agora, linha por linha.

### `public class Ola {`

Em Java, todo código precisa ficar dentro de uma **classe**. Por enquanto, pense na classe como o recipiente que dá nome ao programa. A palavra `class` diz que estamos criando uma classe, e `Ola` é o nome que escolhemos para ela. A palavra `public` quer dizer que a classe pode ser usada de qualquer lugar. O módulo de Orientação a Objetos explica classes em detalhes.

### `public static void main(String[] args) {`

Esta linha cria um **método**: um bloco de instruções com nome. O método `main` (principal, em inglês) é especial: é **por onde o programa começa**. Quando você manda executar a classe `Ola`, a JVM procura exatamente este método e executa as instruções dentro dele, de cima para baixo.

Cada palavra tem um papel:

| Parte | Significado resumido |
|---|---|
| `public` | O método pode ser chamado de fora da classe. A JVM precisa disso para iniciar o programa. |
| `static` | O método pode ser executado sem criar um objeto da classe antes. Você vai entender isso no módulo de Orientação a Objetos. |
| `void` | O método não devolve nenhum resultado quando termina. |
| `main` | O nome que a JVM procura para começar. |
| `String[] args` | Uma lista de textos que pode ser passada ao programa pelo terminal. `args` é só o nome dessa lista. |

> [!NOTE]
> Não se preocupe em entender tudo agora. No começo, é normal tratar essa linha como uma fórmula que você copia em todo programa. No Java 21, é assim que se escreve o `main`: só o nome do parâmetro (`args`) costuma variar. Versões mais novas do Java aceitam formas mais curtas, mas esta trilha usa a forma completa, que funciona em todas.

### `System.out.println("Olá!");`

Esta é a instrução que faz algo visível: mostra `Olá!` na tela. Ela usa a biblioteca padrão do Java:

- `System` é uma classe da biblioteca padrão que dá acesso a recursos do sistema.
- `out` é a **saída padrão**: o lugar onde o programa escreve, que normalmente é o terminal.
- `println` (de *print line*, imprimir linha) escreve o texto e depois **pula para a linha seguinte**.
- `"Olá!"` é o texto a ser escrito. Em Java, um texto fica **entre aspas duplas**. As aspas não aparecem na saída.

Os pontos ligam as partes: "no `System`, pegue a saída `out` e use o `println` nela".

Toda instrução em Java termina com **`;`** (ponto e vírgula). Ele funciona como o ponto final de uma frase: marca onde uma instrução acaba.

### Espaços e recuo

O recuo (os espaços no começo das linhas) não muda o funcionamento do programa: o Java usa as chaves para saber onde cada bloco começa e termina. Mesmo assim, recue sempre o conteúdo de cada bloco com 4 espaços. Isso deixa claro, só de olhar, o que está dentro do quê.

> [!IMPORTANT]
> Java diferencia **maiúsculas de minúsculas** (em inglês, é *case sensitive*). `System` e `system` são nomes diferentes, assim como `Ola` e `ola`. Copie os nomes exatamente como aparecem.

## 3. Compile e execute

No terminal, confira que você está na pasta `java-estudos`: use `pwd` para ver a pasta atual e `ls` para listar os arquivos, e `Ola.java` deve aparecer na lista. Se não estiver, digite `cd java-estudos`. Depois, digite:

```text
javac Ola.java
```

Se o código estiver correto, o `javac` **não mostra nada**. Em programação, silêncio costuma significar sucesso. Rode `ls` de novo e você verá um arquivo novo. O formato da lista muda conforme o sistema (no PowerShell, ela vem numa tabela com data e tamanho); o importante é aparecer `Ola.class`:

```text
Ola.class
Ola.java
```

O `Ola.class` contém o bytecode gerado pelo compilador. Agora execute:

```text
java Ola
```

Saída esperada:

```text
Olá!
```

Repare que o comando `java` recebe o **nome da classe** (`Ola`), sem a extensão `.class`. Se você digitar `java Ola.class`, a JVM procura uma classe chamada `Ola.class` e responde `Error: Could not find or load main class Ola.class`.

### O atalho para programas de um arquivo só

Desde o Java 11, um programa que cabe num único arquivo pode ser executado sem chamar o `javac` antes:

```text
java Ola.java
```

Nesse caso, o `java` compila o arquivo na memória e executa na hora, sem criar o `.class`. É prático para os exercícios desta trilha. Em projetos com vários arquivos, o caminho continua sendo compilar com `javac` e executar com `java`.

## 4. O nome do arquivo precisa bater com o da classe

Uma classe marcada como `public` precisa ficar num arquivo com **exatamente o mesmo nome**, inclusive nas maiúsculas, seguido de `.java`. `public class Ola` vai em `Ola.java`. Se você salvar esse código num arquivo chamado `Programa.java`, o `javac` recusa:

```text
Programa.java:1: error: class Ola is public, should be declared in a file named Ola.java
public class Ola {
       ^
1 error
```

A mensagem diz: "a classe `Ola` é pública e deveria estar num arquivo chamado `Ola.java`". Renomeie o arquivo ou mude o nome da classe para que os dois combinem.

## 5. Como ler uma mensagem de erro

Errar faz parte de programar, e o compilador é seu aliado: ele aponta o problema antes de o programa rodar. As mensagens do `javac` vêm em inglês, mas seguem sempre o mesmo formato. Veja o que acontece se você esquecer o `;` no fim da instrução:

```java
public class Ola {
    public static void main(String[] args) {
        System.out.println("Olá!")
    }
}
```

```text
Ola.java:3: error: ';' expected
        System.out.println("Olá!")
                                  ^
1 error
```

Leia a mensagem por partes:

1. `Ola.java:3` indica o **arquivo** e o **número da linha** onde o compilador percebeu o problema.
2. `error: ';' expected` é a **descrição**: "esperava um `;`".
3. A linha seguinte repete o código, e o `^` aponta a **posição exata**.
4. `1 error` é o total de erros encontrados.

Os erros mais comuns de quem está começando, e as mensagens que eles produzem:

| Erro | Mensagem do `javac` | O que significa |
|---|---|---|
| Esquecer o `;` | `';' expected` | Faltou o ponto e vírgula no fim da instrução |
| Escrever `system` em vez de `System` | `package system does not exist` | O compilador não reconhece o nome `system`; Java diferencia maiúsculas de minúsculas |
| Esquecer de fechar as aspas | `unclosed string literal` | O texto começou com `"` e não terminou |
| Esquecer uma `}` | `reached end of file while parsing` | O arquivo acabou antes de fechar todos os blocos |
| Nome do arquivo diferente do da classe pública | `class Ola is public, should be declared in a file named Ola.java` | Renomeie o arquivo ou a classe |

> [!TIP]
> Se o compilador mostrar vários erros, corrija **o primeiro** e compile de novo. Um único erro, como uma chave esquecida, pode confundir o compilador e gerar outros erros que somem sozinhos. E lembre-se de **salvar** o arquivo antes de compilar: o `javac` lê o que está gravado, não o que está na tela do editor.

## 6. `print`, `println` e linhas em branco

Além do `println`, existe o `print`, que escreve o texto **sem** pular de linha. O próximo texto continua na mesma linha. Crie o arquivo `Saida.java`:

```java
public class Saida {
    public static void main(String[] args) {
        System.out.print("a");
        System.out.println("b");
        System.out.println("c");
        System.out.println();
        System.out.println("fim");
    }
}
```

Execute com `java Saida.java`. Saída esperada:

```text
ab
c

fim
```

Acompanhe o que aconteceu:

1. `print("a")` escreveu `a` e **ficou na mesma linha**.
2. `println("b")` escreveu `b` logo depois do `a` e pulou de linha.
3. `println("c")` escreveu `c` numa linha nova e pulou de linha.
4. `println()`, sem texto, só pulou uma linha, deixando uma linha em branco.
5. `println("fim")` escreveu `fim`.

## 7. Comentários

**Comentários** são anotações para pessoas. O compilador ignora tudo o que estiver dentro deles, então eles não mudam o que o programa faz. Use comentários para explicar a intenção de um trecho, deixar lembretes ou desativar uma linha temporariamente. Java tem três tipos:

```java
public class Comentarios {
    /** Comentário de documentação (Javadoc): descreve o método abaixo. */
    public static void main(String[] args) {
        // Comentário de uma linha: vai do // até o fim da linha.
        System.out.println("comentários não executam"); // também pode vir depois do código

        /* Comentário de várias linhas:
           começa com barra e asterisco
           e termina com asterisco e barra. */

        // System.out.println("esta linha está desativada");
    }
}
```

Saída esperada:

```text
comentários não executam
```

| Tipo | Forma | Uso |
|---|---|---|
| Uma linha | `// texto` | Notas curtas |
| Várias linhas | `/* texto */` | Explicações mais longas |
| Documentação | `/** texto */` | Descrever classes e métodos. A ferramenta `javadoc` transforma esses comentários em páginas de documentação. |

## Pratique

**1.** Sem executar, diga o que este trecho mostra no terminal:

```java
System.out.print("Java ");
System.out.print("é ");
System.out.println("legal");
System.out.println("!");
```

<details>
<summary>Ver resposta</summary>

```text
Java é legal
!
```

Os dois `print` mantêm o texto na mesma linha. O primeiro `println` termina a linha depois de `legal`, então o `!` aparece na linha seguinte.

</details>

**2.** Encontre os erros deste programa, salvo no arquivo `Teste.java`:

```java
public class Teste {
    public static void main(String[] args) {
        system.out.println("Testando)
    }
```

<details>
<summary>Ver resposta</summary>

1. `system` deveria ser `System`, com S maiúsculo.
2. Faltam as aspas que fecham o texto e o `;` no fim da instrução: `("Testando");`.
3. Falta a `}` que fecha a classe, na última linha.

Ao compilar, o `javac` acusa primeiro `unclosed string literal` e `reached end of file while parsing`. O erro do `system` só aparece depois que esses dois forem corrigidos e você compilar de novo. É por isso que vale corrigir o primeiro erro e compilar outra vez.

Versão corrigida:

```java
public class Teste {
    public static void main(String[] args) {
        System.out.println("Testando");
    }
}
```

</details>

**3.** Crie o arquivo `Apresentacao.java` com um programa que mostre exatamente estas três linhas:

```text
Meu nome é Ana.
Estou aprendendo Java.
Este é meu primeiro programa!
```

<details>
<summary>Ver uma pista</summary>

A classe precisa se chamar `Apresentacao`, igual ao nome do arquivo. Use um `println` para cada linha.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Apresentacao {
    public static void main(String[] args) {
        System.out.println("Meu nome é Ana.");
        System.out.println("Estou aprendendo Java.");
        System.out.println("Este é meu primeiro programa!");
    }
}
```

Execute com `java Apresentacao.java`. Saída esperada:

```text
Meu nome é Ana.
Estou aprendendo Java.
Este é meu primeiro programa!
```

Troque `Ana` pelo seu nome, se quiser.

</details>

## Resumo

- Todo código Java fica dentro de uma **classe**. O programa começa pelo método `public static void main(String[] args)`.
- `System.out.println("texto")` mostra o texto e pula de linha; `print` mostra sem pular.
- Toda instrução termina com `;`, e cada `{` precisa de uma `}` correspondente.
- Uma classe `public` fica num arquivo com o mesmo nome: `public class Ola` vai em `Ola.java`.
- Compile com `javac Ola.java` (gera `Ola.class`) e execute com `java Ola`, sem a extensão. Para um arquivo só, `java Ola.java` faz as duas coisas.
- Mensagens de erro mostram arquivo, linha e descrição. Corrija o primeiro erro e compile de novo.
- Comentários (`//`, `/* */` e `/** */`) são ignorados pelo compilador.
