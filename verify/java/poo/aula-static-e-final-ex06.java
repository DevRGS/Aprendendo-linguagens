// verifica: aula static-e-final, exemplo 6 do Markdown (06-static-e-final.md)
// saida:
// 3
// Central
// 3.141592653589793
public class Constantes {
    public static void main(String[] args) {
        System.out.println(Config.MAX_TENTATIVAS);
        System.out.println(Config.NOME_DO_APP);
        System.out.println(Math.PI);
    }
}

class Config {
    static final int MAX_TENTATIVAS = 3;
    static final String NOME_DO_APP = "Central";
}
