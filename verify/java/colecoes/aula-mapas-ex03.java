// verifica: aula mapas, exemplo 3 do Markdown (03-mapas.md)
// saida:
// {lua=1, mar=1, sol=3}
import java.util.*;

public class ContarPalavras {
    public static void main(String[] args) {
        String[] palavras = {"sol", "lua", "sol", "mar", "sol"};
        Map<String, Integer> contagem = new TreeMap<>();
        for (String p : palavras) {
            contagem.put(p, contagem.getOrDefault(p, 0) + 1);
        }
        System.out.println(contagem);
    }
}
