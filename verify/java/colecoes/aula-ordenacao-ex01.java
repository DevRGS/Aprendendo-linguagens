// verifica: aula ordenacao, exemplo 1 do Markdown (05-ordenacao.md)
// saida:
// [1, 2, 5, 9]
// [banana, maçã, uva]
import java.util.*;

public class OrdemNatural {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>(List.of(5, 2, 9, 1));
        Collections.sort(numeros);
        System.out.println(numeros);

        List<String> frutas = new ArrayList<>(List.of("uva", "banana", "maçã"));
        Collections.sort(frutas);
        System.out.println(frutas);
    }
}
