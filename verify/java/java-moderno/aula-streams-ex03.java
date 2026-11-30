// verifica: aula streams, exemplo 3 do Markdown (02-streams.md)
// saida:
// 3
// true
// true
// true
// Menor: 15
// Menor: 17
import java.util.*;

public class Terminais {
    public static void main(String[] args) {
        List<Integer> idades = List.of(15, 22, 17, 30, 41);

        System.out.println(idades.stream().filter(i -> i >= 18).count());
        System.out.println(idades.stream().anyMatch(i -> i > 40));
        System.out.println(idades.stream().allMatch(i -> i > 10));
        System.out.println(idades.stream().noneMatch(i -> i < 0));
        idades.stream().filter(i -> i < 18).forEach(i -> System.out.println("Menor: " + i));
    }
}
