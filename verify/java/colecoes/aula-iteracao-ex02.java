// verifica: aula iteracao, exemplo 2 do Markdown (04-iteracao.md)
// saida:
// 1. Ana
// 2. Bia
// 3. Caio
import java.util.*;

public class ComIndice {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bia", "Caio");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println((i + 1) + ". " + nomes.get(i));
        }
    }
}
