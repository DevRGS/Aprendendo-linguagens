// verifica: aula condicionais, exemplo 11 do Markdown (04-condicionais.md)
// saida:
// Domingo
public class NomeDoDia {
    public static void main(String[] args) {
        int dia = 1;
        String nome = switch (dia) {
            case 1 -> "Domingo";
            case 7 -> "Sábado";
            default -> "Dia útil";
        };
        System.out.println(nome);
    }
}
