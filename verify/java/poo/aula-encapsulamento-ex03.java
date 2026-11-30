// verifica: aula encapsulamento, exemplo 3 do Markdown (03-encapsulamento.md)
// erro-contem: saldo has private access in Conta
// espera: erro-de-compilacao
public class Tentativa {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.saldo = 1000;
    }
}

class Conta {
    private double saldo;
}
