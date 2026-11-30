// verifica: aula conjuntos, exemplo 7 do Markdown (02-conjuntos.md)
// saida:
// 1
import java.util.*;

public class ComEquals {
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

    @Override
    public boolean equals(Object outro) {
        if (!(outro instanceof Ponto)) {
            return false;
        }
        Ponto p = (Ponto) outro;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
