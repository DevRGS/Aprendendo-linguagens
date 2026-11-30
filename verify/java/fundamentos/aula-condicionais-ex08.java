// verifica: aula condicionais, exemplo 8 do Markdown (04-condicionais.md)
// saida:
// Segunda
public class DiaDaSemana {
    public static void main(String[] args) {
        int dia = 2;
        switch (dia) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            default:
                System.out.println("Outro dia");
        }
    }
}
