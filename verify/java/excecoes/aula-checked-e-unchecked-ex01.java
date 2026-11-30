// verifica: aula checked-e-unchecked, exemplo 1 do Markdown (03-checked-e-unchecked.md)
// espera: excecao IllegalArgumentException
public class Saque {
    public static void main(String[] args) {
        sacar(50);
        sacar(-10);
        System.out.println("Fim");
    }

    static void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque inválido: " + valor);
        }
        System.out.println("Sacando " + valor);
    }
}
