// verifica: aula variaveis-e-tipos, exemplo 8 do Markdown (01-variaveis-e-tipos.md)
// erro-contem: cannot assign a value to final variable PI
// espera: erro-de-compilacao
public class Constante {
    public static void main(String[] args) {
        final double PI = 3.14159;
        PI = 3;
    }
}
