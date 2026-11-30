// verifica: aula heranca-e-polimorfismo, exemplo 9 do Markdown (04-heranca-e-polimorfismo.md)
// saida:
// 2 Veículo com 2 rodas
public class Teste {
    public static void main(String[] args) {
        Veiculo v = new Moto();
        System.out.println(v.rodas() + " " + v.descricao());
    }
}

class Veiculo {
    int rodas() {
        return 4;
    }

    String descricao() {
        return "Veículo com " + rodas() + " rodas";
    }
}

class Moto extends Veiculo {
    @Override
    int rodas() {
        return 2;
    }
}
