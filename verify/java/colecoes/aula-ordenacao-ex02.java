// verifica: aula ordenacao, exemplo 2 do Markdown (05-ordenacao.md)
// saida:
// [Ana, bruno, faca, zebra, Érica, ética]
// [Ana, bruno, Érica, ética, faca, zebra]
import java.text.Collator;
import java.util.*;

public class OrdemAlfabetica {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("ética", "faca", "zebra", "Érica", "Ana", "bruno"));

        Collections.sort(nomes);
        System.out.println(nomes);

        nomes.sort(Collator.getInstance(Locale.forLanguageTag("pt-BR")));
        System.out.println(nomes);
    }
}
