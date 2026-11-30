// verifica: aula listas, exemplo 2 do Markdown (01-listas.md)
// erro-contem: no suitable method found for add(int)
// espera: erro-de-compilacao
import java.util.*;

public class TipoErrado {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        nomes.add(42);
    }
}
