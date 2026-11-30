// verifica: aula switch-e-pattern-matching, exemplo 5 do Markdown (06-switch-e-pattern-matching.md)
// saida:
// círculo: 3.14
// quadrado: 4.0
public class Areas {
    public static void main(String[] args) {
        Forma[] formas = { new Circulo(1), new Quadrado(2) };
        for (Forma f : formas) {
            System.out.println(nome(f) + ": " + area(f));
        }
    }

    static String nome(Forma f) {
        return switch (f) {
            case Circulo c -> "círculo";
            case Quadrado q -> "quadrado";
        };
    }

    static double area(Forma f) {
        return switch (f) {
            case Circulo c -> 3.14 * c.raio() * c.raio();
            case Quadrado q -> q.lado() * q.lado();
        };
    }
}

sealed interface Forma permits Circulo, Quadrado {}

record Circulo(double raio) implements Forma {}

record Quadrado(double lado) implements Forma {}
