// verifica: aula o-que-sao, exemplo 2 do Markdown (01-o-que-sao.md)
// espera: excecao ArrayIndexOutOfBoundsException
public class Teste {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};
        System.out.println("A");
        System.out.println(numeros[3]);
        System.out.println("B");
    }
}
