// verifica: aula listas, exemplo 7 do Markdown (01-listas.md)
// espera: excecao UnsupportedOperationException
import java.util.*;

public class Imutavel {
    public static void main(String[] args) {
        List<String> cores = List.of("azul", "verde");
        System.out.println(cores);
        cores.add("roxo");
    }
}
