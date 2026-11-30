// verifica: aula switch-e-pattern-matching, exemplo 1 do Markdown (06-switch-e-pattern-matching.md)
// saida:
// fim de semana
// dia útil
// inválido: 9
public class TipoDeDia {
    public static void main(String[] args) {
        System.out.println(tipo(1));
        System.out.println(tipo(3));
        System.out.println(tipo(9));
    }

    static String tipo(int dia) {
        return switch (dia) {
            case 1, 7 -> "fim de semana";
            case 2, 3, 4, 5, 6 -> {
                String t = "dia útil";
                yield t;
            }
            default -> "inválido: " + dia;
        };
    }
}
