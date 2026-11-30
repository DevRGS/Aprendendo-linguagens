// verifica: aula streams, exemplo 8 do Markdown (02-streams.md)
// saida:
// Aprovados: 3
// Média: 6.25
import java.util.*;

public class Notas {
    public static void main(String[] args) {
        List<Double> notas = List.of(7.5, 4.0, 9.0, 5.5, 8.0, 3.5);
        long aprovados = notas.stream().filter(n -> n >= 6).count();
        double media = notas.stream().mapToDouble(n -> n).average().orElse(0);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Média: " + media);
    }
}
