// verifica: aula mapas, exemplo 5 do Markdown (03-mapas.md)
// saida:
// azul: 3
// roxo: 1
// verde: 2
import java.util.*;

public class Votacao {
    public static void main(String[] args) {
        String[] votos = {"azul", "verde", "azul", "roxo", "azul", "verde"};
        Map<String, Integer> contagem = new TreeMap<>();
        for (String cor : votos) {
            contagem.put(cor, contagem.getOrDefault(cor, 0) + 1);
        }
        for (Map.Entry<String, Integer> par : contagem.entrySet()) {
            System.out.println(par.getKey() + ": " + par.getValue());
        }
    }
}
