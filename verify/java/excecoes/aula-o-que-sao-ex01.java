// verifica: aula o-que-sao, exemplo 1 do Markdown (01-o-que-sao.md)
// espera: excecao ArithmeticException
public class Divisao {
    public static void main(String[] args) {
        System.out.println("Começando");
        System.out.println(dividir(10, 0));
        System.out.println("Terminando");
    }

    static int dividir(int a, int b) {
        return a / b;
    }
}
