// verifica: aula heranca-e-polimorfismo, exemplo 10 do Markdown (04-heranca-e-polimorfismo.md)
// saida:
// Ana: 300.0
// Caio: 1000.0
public class Funcionarios {
    public static void main(String[] args) {
        Funcionario[] equipe = {
            new Funcionario("Ana", 3000),
            new Gerente("Caio", 5000)
        };
        for (Funcionario f : equipe) {
            System.out.println(f.nome + ": " + f.bonus());
        }
    }
}

class Funcionario {
    protected String nome;
    protected double salario;

    Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    double bonus() {
        return salario * 0.10;
    }
}

class Gerente extends Funcionario {
    Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    double bonus() {
        return salario * 0.20;
    }
}
