// verifica: aula static-e-final, exemplo 7 do Markdown (06-static-e-final.md)
// saida:
// 2 1 3
public class Teste {
    public static void main(String[] args) {
        Placar a = new Placar();
        Placar b = new Placar();
        a.marcar();
        a.marcar();
        b.marcar();
        System.out.println(a.meusPontos + " " + b.meusPontos + " " + Placar.totalDePontos);
    }
}

class Placar {
    static int totalDePontos = 0;
    int meusPontos = 0;

    void marcar() {
        meusPontos++;
        totalDePontos++;
    }
}
