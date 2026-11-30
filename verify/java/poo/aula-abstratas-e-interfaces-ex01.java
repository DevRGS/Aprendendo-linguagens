// verifica: aula abstratas-e-interfaces, exemplo 1 do Markdown (05-abstratas-e-interfaces.md)
// saida:
// Retângulo com área 12.0
// Círculo com área 3.14
public class Desenho {
    public static void main(String[] args) {
        Forma[] formas = { new Retangulo(3, 4), new Circulo(1) };
        for (Forma f : formas) {
            System.out.println(f.descrever());
        }
    }
}

abstract class Forma {
    private String nome;

    Forma(String nome) {
        this.nome = nome;
    }

    abstract double area();

    String descrever() {
        return nome + " com área " + area();
    }
}

class Retangulo extends Forma {
    private double largura;
    private double altura;

    Retangulo(double largura, double altura) {
        super("Retângulo");
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    double area() {
        return largura * altura;
    }
}

class Circulo extends Forma {
    private double raio;

    Circulo(double raio) {
        super("Círculo");
        this.raio = raio;
    }

    @Override
    double area() {
        return 3.14 * raio * raio;
    }
}
