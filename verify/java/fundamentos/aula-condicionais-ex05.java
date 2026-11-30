// verifica: aula condicionais, exemplo 5 do Markdown (04-condicionais.md)
// erro-contem: incompatible types: int cannot be converted to boolean
// espera: erro-de-compilacao
public class Igualdade {
    public static void main(String[] args) {
        int x = 5;
        if (x = 5) {
            System.out.println("cinco");
        }
    }
}
