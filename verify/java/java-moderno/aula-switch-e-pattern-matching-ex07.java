// verifica: aula switch-e-pattern-matching, exemplo 7 do Markdown (06-switch-e-pattern-matching.md)
// saida:
// Pix de 50.0
// Cartão: 3x de 40.0
public class Pagamentos {
    public static void main(String[] args) {
        System.out.println(descrever(new Pix(50)));
        System.out.println(descrever(new Cartao(120, 3)));
    }

    static String descrever(Pagamento p) {
        return switch (p) {
            case Pix(double valor) -> "Pix de " + valor;
            case Cartao(double valor, int parcelas) -> "Cartão: " + parcelas + "x de " + valor / parcelas;
        };
    }
}

sealed interface Pagamento permits Pix, Cartao {}

record Pix(double valor) implements Pagamento {}

record Cartao(double valor, int parcelas) implements Pagamento {}
