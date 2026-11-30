// verifica: aula classes-e-objetos, exemplo 8 do Markdown (01-classes-e-objetos.md)
// saida:
// Área: 12.0
// Perímetro: 14.0
public class Retangulos {
    public static void main(String[] args) {
        Retangulo r = new Retangulo();
        r.largura = 3;
        r.altura = 4;
        System.out.println("Área: " + r.area());
        System.out.println("Perímetro: " + r.perimetro());
    }
}

class Retangulo {
    double largura;
    double altura;

    double area() {
        return largura * altura;
    }

    double perimetro() {
        return 2 * (largura + altura);
    }
}
