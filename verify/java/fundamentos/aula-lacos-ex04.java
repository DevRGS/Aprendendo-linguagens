// verifica: aula lacos, exemplo 4 do Markdown (05-lacos.md)
// erro-contem: cannot find symbol
// espera: erro-de-compilacao
public class Escopo {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
        }
        System.out.println(i);
    }
}
