// verifica: aula switch-e-pattern-matching, exemplo 6 do Markdown (06-switch-e-pattern-matching.md)
// saida:
// na origem
// em (2, 5)
// não é um ponto
// Soma das coordenadas: 7
public class Onde {
    public static void main(String[] args) {
        System.out.println(onde(new Ponto(0, 0)));
        System.out.println(onde(new Ponto(2, 5)));
        System.out.println(onde("texto"));

        Object o = new Ponto(3, 4);
        if (o instanceof Ponto(int x, int y)) {
            System.out.println("Soma das coordenadas: " + (x + y));
        }
    }

    static String onde(Object o) {
        return switch (o) {
            case Ponto(int x, int y) when x == 0 && y == 0 -> "na origem";
            case Ponto(int x, int y) -> "em (" + x + ", " + y + ")";
            default -> "não é um ponto";
        };
    }
}

record Ponto(int x, int y) {}
