// verifica: aula iteracao, exemplo 6 do Markdown (04-iteracao.md)
// saida:
// Removida: abacaxi
// Removida: computador
// [sol, mar, lua]
import java.util.*;

public class Filtro {
    public static void main(String[] args) {
        List<String> palavras = new ArrayList<>(List.of("sol", "abacaxi", "mar", "computador", "lua"));
        Iterator<String> it = palavras.iterator();
        while (it.hasNext()) {
            String palavra = it.next();
            if (palavra.length() > 3) {
                System.out.println("Removida: " + palavra);
                it.remove();
            }
        }
        System.out.println(palavras);
    }
}
