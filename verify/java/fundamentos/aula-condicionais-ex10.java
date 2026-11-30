// verifica: aula condicionais, exemplo 10 do Markdown (04-condicionais.md)
// saida:
// Fim de semana
public class TipoDeDia {
    public static void main(String[] args) {
        int dia = 7;
        switch (dia) {
            case 1, 7 -> System.out.println("Fim de semana");
            case 2, 3, 4, 5, 6 -> System.out.println("Dia útil");
            default -> System.out.println("Dia inválido");
        }
    }
}
