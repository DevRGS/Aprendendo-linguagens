// verifica: aula mapas, exemplo 1 do Markdown (03-mapas.md)
// saida:
// 10
// null
// 2
// 7
// 2
import java.util.*;

public class Estoque {
    public static void main(String[] args) {
        Map<String, Integer> estoque = new HashMap<>();
        estoque.put("caneta", 10);
        estoque.put("caderno", 5);

        System.out.println(estoque.get("caneta"));
        System.out.println(estoque.get("borracha"));
        System.out.println(estoque.size());

        estoque.put("caneta", 7);
        System.out.println(estoque.get("caneta"));
        System.out.println(estoque.size());
    }
}
