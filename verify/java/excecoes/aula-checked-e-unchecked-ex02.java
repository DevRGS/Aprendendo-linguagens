// verifica: aula checked-e-unchecked, exemplo 2 do Markdown (03-checked-e-unchecked.md)
// saida:
// Erro: Valor de saque inválido: -10.0
// Fim
public class SaqueTratado {
    public static void main(String[] args) {
        try {
            sacar(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("Fim");
    }

    static void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque inválido: " + valor);
        }
        System.out.println("Sacando " + valor);
    }
}
