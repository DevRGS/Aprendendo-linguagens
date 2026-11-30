// verifica: aula streams, exemplo 2 do Markdown (02-streams.md)
// saida:
// [DAVI, CAIO, BIA]
import java.util.*;

public class Intermediarias {
    public static void main(String[] args) {
        List<String> nomes = List.of("ana", "bia", "caio", "ana", "davi", "eva");

        List<String> resultado = nomes.stream()
            .distinct()
            .map(String::toUpperCase)
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .limit(3)
            .toList();

        System.out.println(resultado);
    }
}
