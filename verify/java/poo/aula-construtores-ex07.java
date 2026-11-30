// verifica: aula construtores, exemplo 7 do Markdown (02-construtores.md)
// saida:
// Ana: 100.0
// Caio: 0.0
public class Contas {
    public static void main(String[] args) {
        ContaBancaria a = new ContaBancaria("Ana", 100);
        ContaBancaria c = new ContaBancaria("Caio");
        System.out.println(a.titular + ": " + a.saldo);
        System.out.println(c.titular + ": " + c.saldo);
    }
}

class ContaBancaria {
    String titular;
    double saldo;

    ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    ContaBancaria(String titular) {
        this(titular, 0);
    }
}
