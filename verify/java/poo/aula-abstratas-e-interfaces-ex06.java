// verifica: aula abstratas-e-interfaces, exemplo 6 do Markdown (05-abstratas-e-interfaces.md)
// saida:
// Total: 310.0
public class Pagamentos {
    public static void main(String[] args) {
        Pagavel[] contas = { new Boleto(100), new Cartao(200) };
        double total = 0;
        for (Pagavel p : contas) {
            total += p.valorAPagar();
        }
        System.out.println("Total: " + total);
    }
}

interface Pagavel {
    double valorAPagar();
}

class Boleto implements Pagavel {
    private double valor;

    Boleto(double valor) {
        this.valor = valor;
    }

    @Override
    public double valorAPagar() {
        return valor;
    }
}

class Cartao implements Pagavel {
    private double valor;

    Cartao(double valor) {
        this.valor = valor;
    }

    @Override
    public double valorAPagar() {
        return valor * 1.05;
    }
}
