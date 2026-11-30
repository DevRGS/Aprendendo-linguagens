// verifica: aula lambdas, exemplo 1 do Markdown (01-lambdas.md)
// saida:
// [abacaxi, computador]
// [abacaxi, asa]
import java.util.*;

public class Filtrar {
    public static void main(String[] args) {
        List<String> palavras = new ArrayList<>(List.of("sol", "abacaxi", "asa", "computador", "mar"));

        List<String> longas = new ArrayList<>(palavras);
        longas.removeIf(p -> p.length() <= 3);
        System.out.println(longas);

        List<String> comA = new ArrayList<>(palavras);
        comA.removeIf(p -> !p.startsWith("a"));
        System.out.println(comA);
    }
}
