// verifica: aula listas, exemplo 1 do Markdown (01-listas.md)
// saida:
// []
// [Ana, Bia, Caio]
// 3
// Ana
import java.util.ArrayList;
import java.util.List;

public class Turma {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        System.out.println(nomes);

        nomes.add("Ana");
        nomes.add("Bia");
        nomes.add("Caio");

        System.out.println(nomes);
        System.out.println(nomes.size());
        System.out.println(nomes.get(0));
    }
}
