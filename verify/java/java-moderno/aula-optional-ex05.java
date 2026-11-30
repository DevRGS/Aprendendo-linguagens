// verifica: aula optional, exemplo 5 do Markdown (03-optional.md)
// saida:
// Caio
// ninguém
import java.util.*;

public class StreamsComOptional {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bia", "Caio");

        String comC = nomes.stream()
            .filter(n -> n.startsWith("C"))
            .findFirst()
            .orElse("ninguém");
        String comZ = nomes.stream()
            .filter(n -> n.startsWith("Z"))
            .findFirst()
            .orElse("ninguém");

        System.out.println(comC);
        System.out.println(comZ);
    }
}
