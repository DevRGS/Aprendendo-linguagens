// verifica: aula conjuntos, exemplo 6 do Markdown (02-conjuntos.md)
// saida:
// 2
import java.util.*;

public class SemEquals {
    public static void main(String[] args) {
        Set<Ponto> pontos = new HashSet<>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        System.out.println(pontos.size());
    }
}

class Ponto {
    int x;
    int y;

    Ponto(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
