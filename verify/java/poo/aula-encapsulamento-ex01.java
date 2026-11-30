// verifica: aula encapsulamento, exemplo 1 do Markdown (03-encapsulamento.md)
// saida:
// -5000.0
public class SemProtecao {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.saldo = 100;
        c.saldo = -5000;
        System.out.println(c.saldo);
    }
}

class Conta {
    double saldo;
}
