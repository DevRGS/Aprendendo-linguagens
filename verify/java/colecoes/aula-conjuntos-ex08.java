// verifica: aula conjuntos, exemplo 8 do Markdown (02-conjuntos.md)
// saida:
// Presentes: [Ana, Caio, Bia]
// Total: 3
import java.util.*;

public class Chamada {
    public static void main(String[] args) {
        String[] respostas = {"Ana", "Caio", "Ana", "Bia", "Caio", "Ana"};
        Set<String> presentes = new LinkedHashSet<>();
        for (String nome : respostas) {
            presentes.add(nome);
        }
        System.out.println("Presentes: " + presentes);
        System.out.println("Total: " + presentes.size());
    }
}
