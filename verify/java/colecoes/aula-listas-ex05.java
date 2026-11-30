// verifica: aula listas, exemplo 5 do Markdown (01-listas.md)
// saida:
// Primeira: 7
// Média: 8.666666666666666
import java.util.*;

public class Notas {
    public static void main(String[] args) {
        List<Integer> notas = new ArrayList<>();
        notas.add(7);
        notas.add(9);
        notas.add(10);

        int primeira = notas.get(0);
        int soma = 0;
        for (int nota : notas) {
            soma += nota;
        }
        System.out.println("Primeira: " + primeira);
        System.out.println("Média: " + (double) soma / notas.size());
    }
}
