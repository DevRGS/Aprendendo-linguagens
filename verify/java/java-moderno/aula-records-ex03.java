// verifica: aula records, exemplo 3 do Markdown (05-records.md)
// saida:
// 2
// origem
import java.util.*;

public class RecordsEmColecoes {
    public static void main(String[] args) {
        Set<Ponto> pontos = new HashSet<>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(5, 5));
        System.out.println(pontos.size());

        Map<Ponto, String> nomes = new HashMap<>();
        nomes.put(new Ponto(0, 0), "origem");
        System.out.println(nomes.get(new Ponto(0, 0)));
    }
}

record Ponto(int x, int y) {}
