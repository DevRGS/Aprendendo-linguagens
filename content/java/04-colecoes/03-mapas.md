# Mapas

Pense numa agenda de telefones. Você não procura um número pela posição ("o 37º contato"); você procura pelo **nome** da pessoa, e a agenda devolve o **telefone**. Um dicionário funciona igual: a partir da palavra, você encontra o significado.

Em Java, essa estrutura se chama **mapa** (`Map`). Ele guarda **pares de chave e valor**: a chave é o que você usa para procurar (o nome), e o valor é o que você quer encontrar (o telefone). As chaves **não se repetem**: cada chave aponta para um único valor.

## Criando e usando um mapa

```java
import java.util.*;

public class Estoque {
    public static void main(String[] args) {
        Map<String, Integer> estoque = new HashMap<>();
        estoque.put("caneta", 10);
        estoque.put("caderno", 5);

        System.out.println(estoque.get("caneta"));
        System.out.println(estoque.get("borracha"));
        System.out.println(estoque.size());

        estoque.put("caneta", 7);
        System.out.println(estoque.get("caneta"));
        System.out.println(estoque.size());
    }
}
```

Saída esperada:

```text
10
null
2
7
2
```

- `Map<String, Integer>` declara um mapa com chaves do tipo `String` e valores do tipo `Integer`. Os dois tipos ficam entre `< >`, separados por vírgula.
- `put(chave, valor)` guarda um par.
- `get(chave)` devolve o valor associado à chave. Para uma chave que **não existe**, como `"borracha"`, devolve `null`.
- `put` com uma chave que **já existe** não cria um par novo: **substitui** o valor antigo. Por isso a caneta passou de 10 para 7, e o mapa continua com 2 pares.

Como nas outras coleções, `Map` é a interface, e `HashMap` é a implementação mais usada.

## Operações comuns

| Método | O que faz |
|---|---|
| `put(k, v)` | guarda o par; se a chave já existe, troca o valor |
| `get(k)` | devolve o valor, ou `null` se a chave não existe |
| `getOrDefault(k, padrao)` | devolve o valor, ou `padrao` se a chave não existe |
| `containsKey(k)` | `true` se a chave existe |
| `containsValue(v)` | `true` se algum par tem esse valor |
| `remove(k)` | remove o par daquela chave |
| `size()` | quantos pares existem |
| `keySet()` | todas as chaves, como um `Set` |
| `values()` | todos os valores |
| `entrySet()` | todos os pares chave e valor |

## Cuidado com o `null` do `get`

Como `get` devolve `null` para chaves que não existem, guardar o resultado direto num `int` pode quebrar o programa. O Java tenta fazer o unboxing de `null` para `int`, o que é impossível:

```java
import java.util.*;

public class GetNulo {
    public static void main(String[] args) {
        Map<String, Integer> estoque = new HashMap<>();
        int quantidade = estoque.get("borracha");
    }
}
```

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "java.util.Map.get(Object)" is null
	at GetNulo.main(GetNulo.java:6)
```

A mensagem diz que o valor devolvido por `Map.get` era `null`. Há duas formas de evitar o problema:

- Conferir antes com `containsKey(chave)`.
- Usar `getOrDefault(chave, padrao)`, que devolve o valor padrão quando a chave não existe: `int quantidade = estoque.getOrDefault("borracha", 0);` resulta em `0`.

## Contando ocorrências

Um uso clássico de mapas é **contar** quantas vezes cada item aparece. A chave é o item, e o valor é a contagem:

```java
import java.util.*;

public class ContarPalavras {
    public static void main(String[] args) {
        String[] palavras = {"sol", "lua", "sol", "mar", "sol"};
        Map<String, Integer> contagem = new TreeMap<>();
        for (String p : palavras) {
            contagem.put(p, contagem.getOrDefault(p, 0) + 1);
        }
        System.out.println(contagem);
    }
}
```

Saída esperada:

```text
{lua=1, mar=1, sol=3}
```

A linha dentro do laço faz tudo de uma vez. Para cada palavra, ela lê a contagem atual (ou `0`, se a palavra ainda não apareceu), soma 1 e guarda o resultado. Acompanhe a palavra `sol`:

| Volta | Palavra | `getOrDefault("sol", 0)` | Valor guardado |
|---|---|---|---|
| 1ª | sol | 0 (ainda não existe) | 1 |
| 3ª | sol | 1 | 2 |
| 5ª | sol | 2 | 3 |

Com `get` no lugar de `getOrDefault`, a primeira aparição de cada palavra daria `null + 1`, e o programa pararia com `NullPointerException`.

Repare também no formato da impressão de um mapa: `{chave=valor, chave=valor}`. Foi usado um `TreeMap`, que mantém as chaves em ordem, para a saída ser previsível.

## Percorrendo um mapa

Um mapa não tem posições, então não existe `get(0)`. Para percorrer os pares, use `entrySet()`, que devolve todos os pares. Cada par é um objeto do tipo `Map.Entry`, com os métodos `getKey()` e `getValue()`:

```java
import java.util.*;

public class Percorrer {
    public static void main(String[] args) {
        Map<String, Double> precos = new TreeMap<>();
        precos.put("pão", 0.75);
        precos.put("leite", 5.5);
        precos.put("café", 18.9);

        for (Map.Entry<String, Double> par : precos.entrySet()) {
            System.out.println(par.getKey() + ": R$ " + par.getValue());
        }

        System.out.println(precos.keySet());
        System.out.println(precos.values());
    }
}
```

Saída esperada:

```text
café: R$ 18.9
leite: R$ 5.5
pão: R$ 0.75
[café, leite, pão]
[18.9, 5.5, 0.75]
```

- O tipo de cada par é `Map.Entry<String, Double>`, com os mesmos tipos de chave e valor do mapa.
- Se você só precisa das chaves, percorra `keySet()`. Se só precisa dos valores, percorra `values()`.

## Qual implementação usar

As três implementações seguem a mesma ideia dos conjuntos, agora aplicada às **chaves**:

| Implementação | Ordem das chaves ao percorrer |
|---|---|
| `HashMap` | nenhuma ordem garantida (é a mais usada) |
| `LinkedHashMap` | a ordem em que as chaves foram inseridas |
| `TreeMap` | a ordem natural das chaves |

Na dúvida, use `HashMap`. Troque por `LinkedHashMap` ou `TreeMap` quando a ordem de exibição importar.

> [!TIP]
> `Map.of("a", 1, "b", 2)` (Java 9+) cria um mapa pequeno e **imutável**, como o `List.of`. Os argumentos alternam chave e valor. Tentar alterá-lo com `put` ou `remove` lança `UnsupportedOperationException`.

## Pratique

**1.** Sem executar, diga o que este trecho imprime:

```java
Map<String, Integer> m = new HashMap<>();
m.put("a", 1);
m.put("b", 2);
m.put("a", 3);
m.remove("b");
System.out.println(m.get("a") + " " + m.size() + " " + m.containsKey("b"));
```

<details>
<summary>Ver resposta</summary>

```text
3 1 false
```

O segundo `put("a", ...)` troca o valor de `a` para 3. Depois, `b` é removido, e sobra um par.

</details>

**2.** Num `Map<String, Integer>` vazio, o que devolvem `m.get("x")` e `m.getOrDefault("x", 0)`?

<details>
<summary>Ver resposta</summary>

`null` e `0`, respectivamente.

</details>

**3.** Crie o programa `Votacao.java`. O array `String[] votos = {"azul", "verde", "azul", "roxo", "azul", "verde"};` guarda votos para a cor de um time. Conte os votos de cada cor, em ordem alfabética das cores, e mostre o resultado assim:

```text
azul: 3
roxo: 1
verde: 2
```

<details>
<summary>Ver uma pista</summary>

Use um `TreeMap<String, Integer>` e o padrão de contagem com `getOrDefault`. Depois, percorra o `entrySet()`.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.*;

public class Votacao {
    public static void main(String[] args) {
        String[] votos = {"azul", "verde", "azul", "roxo", "azul", "verde"};
        Map<String, Integer> contagem = new TreeMap<>();
        for (String cor : votos) {
            contagem.put(cor, contagem.getOrDefault(cor, 0) + 1);
        }
        for (Map.Entry<String, Integer> par : contagem.entrySet()) {
            System.out.println(par.getKey() + ": " + par.getValue());
        }
    }
}
```

Saída esperada:

```text
azul: 3
roxo: 1
verde: 2
```

</details>

## Resumo

- Um `Map` guarda pares **chave → valor**. As chaves não se repetem.
- `put(k, v)` guarda o par; com uma chave existente, **substitui** o valor.
- `get(k)` devolve o valor ou `null` se a chave não existe. Guardar esse `null` num `int` lança `NullPointerException`.
- `getOrDefault(k, padrao)` devolve um valor padrão para chaves inexistentes. É a base do padrão de contagem.
- Percorra os pares com `for (Map.Entry<K, V> par : mapa.entrySet())`, usando `getKey()` e `getValue()`.
- `HashMap`: nenhuma ordem garantida. `LinkedHashMap`: ordem de inserção. `TreeMap`: ordem natural das chaves.
- `Map.of(...)` cria um mapa imutável (Java 9+).
