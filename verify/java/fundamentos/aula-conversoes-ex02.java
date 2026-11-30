// verifica: aula conversoes, exemplo 2 do Markdown (02-conversoes.md)
// erro-contem: incompatible types: possible lossy conversion from double to int
// espera: erro-de-compilacao
public class SemCast {
    public static void main(String[] args) {
        double preco = 9.99;
        int reais = preco;
    }
}
