// verifica: aula encapsulamento, exemplo 2 do Markdown (03-encapsulamento.md)
// saida:
// Depósito inválido: -50.0
// Saldo insuficiente para sacar 500.0
// Saldo: 70.0
public class ContaSegura {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.depositar(100);
        c.depositar(-50);
        c.sacar(30);
        c.sacar(500);
        System.out.println("Saldo: " + c.getSaldo());
    }
}

class Conta {
    private double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Depósito inválido: " + valor);
            return;
        }
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para sacar " + valor);
            return;
        }
        saldo -= valor;
    }
}
