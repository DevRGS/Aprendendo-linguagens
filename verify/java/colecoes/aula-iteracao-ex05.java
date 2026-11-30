// verifica: aula iteracao, exemplo 5 do Markdown (04-iteracao.md)
// saida:
// [Ana, Bia]
// [1, 3, 5]
import java.util.*;

public class RemoverComRemoveIf {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("", "Ana", "", "Bia"));
        nomes.removeIf(n -> n.isEmpty());
        System.out.println(nomes);

        List<Integer> numeros = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        numeros.removeIf(x -> x % 2 == 0);
        System.out.println(numeros);
    }
}
