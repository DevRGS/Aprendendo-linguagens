// verifica: aula conjuntos, exemplo 5 do Markdown (02-conjuntos.md)
// saida:
// [3, 1, 2]
// 3
import java.util.*;

public class SemRepetidos {
    public static void main(String[] args) {
        List<Integer> comRepetidos = List.of(3, 1, 3, 2, 1);
        Set<Integer> unicos = new LinkedHashSet<>(comRepetidos);
        System.out.println(unicos);

        List<Integer> deVoltaEmLista = new ArrayList<>(unicos);
        System.out.println(deVoltaEmLista.get(0));
    }
}
