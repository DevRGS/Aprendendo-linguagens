// verifica: aula excecoes-personalizadas, exemplo 1 do Markdown (04-excecoes-personalizadas.md)
// saida:
// Saque de 30 feito. Saldo: 70.0
// Saldo insuficiente: faltam 80.0
public class Banco {
    public static void main(String[] args) {
        Conta conta = new Conta(100);
        try {
            conta.sacar(30);
            System.out.println("Saque de 30 feito. Saldo: " + conta.getSaldo());
            conta.sacar(150);
            System.out.println("Esta linha não roda");
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}

class SaldoInsuficienteException extends Exception {
    SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

class Conta {
    private double saldo;

    Conta(double saldo) {
        this.saldo = saldo;
    }

    double getSaldo() {
        return saldo;
    }

    void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente: faltam " + (valor - saldo));
        }
        saldo -= valor;
    }
}
