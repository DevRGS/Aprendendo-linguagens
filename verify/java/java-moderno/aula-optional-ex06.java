// verifica: aula optional, exemplo 6 do Markdown (03-optional.md)
// saida:
// caneta: 10
// borracha: 0
import java.util.*;

public class Estoque {
    static final Map<String, Integer> ESTOQUE = Map.of("caneta", 10, "caderno", 0);

    public static void main(String[] args) {
        System.out.println("caneta: " + quantidade("caneta").orElse(0));
        System.out.println("borracha: " + quantidade("borracha").orElse(0));
    }

    static Optional<Integer> quantidade(String produto) {
        return Optional.ofNullable(ESTOQUE.get(produto));
    }
}
