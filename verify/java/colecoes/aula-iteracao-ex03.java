// verifica: aula iteracao, exemplo 3 do Markdown (04-iteracao.md)
// espera: excecao ConcurrentModificationException
import java.util.*;

public class RemoverErrado {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("", "Ana", "", "Bia"));
        for (String n : nomes) {
            if (n.isEmpty()) {
                nomes.remove(n);
            }
        }
        System.out.println(nomes);
    }
}
