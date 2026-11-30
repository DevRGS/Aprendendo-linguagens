// verifica: aula static-e-final, exemplo 8 do Markdown (06-static-e-final.md)
// saida:
// 20.0 dólares = 100.0 reais
public class Conversor {
    static final double COTACAO_DOLAR = 5.0;

    public static void main(String[] args) {
        double dolares = 20;
        System.out.println(dolares + " dólares = " + paraReais(dolares) + " reais");
    }

    static double paraReais(double dolares) {
        return dolares * COTACAO_DOLAR;
    }
}
