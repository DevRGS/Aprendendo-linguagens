// verifica: aula mapas, exemplo 2 do Markdown (03-mapas.md)
// espera: excecao NullPointerException
import java.util.*;

public class GetNulo {
    public static void main(String[] args) {
        Map<String, Integer> estoque = new HashMap<>();
        int quantidade = estoque.get("borracha");
    }
}
