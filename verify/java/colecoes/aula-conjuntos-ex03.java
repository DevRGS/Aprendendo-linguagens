// verifica: aula conjuntos, exemplo 3 do Markdown (02-conjuntos.md)
// saida:
// [uva, maçã, banana]
// [banana, maçã, uva]
import java.util.*;

public class Ordens {
    public static void main(String[] args) {
        List<String> entrada = List.of("uva", "maçã", "banana", "uva");

        Set<String> porInsercao = new LinkedHashSet<>(entrada);
        Set<String> ordenado = new TreeSet<>(entrada);

        System.out.println(porInsercao);
        System.out.println(ordenado);
    }
}
