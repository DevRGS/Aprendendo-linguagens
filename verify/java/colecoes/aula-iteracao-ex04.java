// verifica: aula iteracao, exemplo 4 do Markdown (04-iteracao.md)
// saida:
// [Ana, Bia]
import java.util.*;

public class RemoverComIterator {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("", "Ana", "", "Bia"));
        Iterator<String> it = nomes.iterator();
        while (it.hasNext()) {
            String n = it.next();
            if (n.isEmpty()) {
                it.remove();
            }
        }
        System.out.println(nomes);
    }
}
