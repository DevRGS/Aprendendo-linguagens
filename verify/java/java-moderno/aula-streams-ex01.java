// verifica: aula streams, exemplo 1 do Markdown (02-streams.md)
// saida:
// [50, 80, 90]
// [50, 80, 90]
import java.util.*;

public class LacoOuStream {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(5, 2, 8, 1, 9);

        List<Integer> comLaco = new ArrayList<>();
        for (int n : numeros) {
            if (n > 3) {
                comLaco.add(n * 10);
            }
        }
        Collections.sort(comLaco);
        System.out.println(comLaco);

        List<Integer> comStream = numeros.stream()
            .filter(n -> n > 3)
            .map(n -> n * 10)
            .sorted()
            .toList();
        System.out.println(comStream);
    }
}
