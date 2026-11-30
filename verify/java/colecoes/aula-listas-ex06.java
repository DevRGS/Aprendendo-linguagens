// verifica: aula listas, exemplo 6 do Markdown (01-listas.md)
// saida:
// [10, 1]
// [10]
import java.util.*;

public class RemoverNumero {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>(List.of(10, 20, 1));
        numeros.remove(1);
        System.out.println(numeros);

        numeros.remove(Integer.valueOf(1));
        System.out.println(numeros);
    }
}
