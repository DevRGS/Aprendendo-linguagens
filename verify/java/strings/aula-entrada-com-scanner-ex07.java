// verifica: aula entrada-com-scanner, exemplo 7 do Markdown (04-entrada-com-scanner.md)
// saida:
// [Maria]
// [ Silva]
// 30
import java.util.Scanner;

public class SemTeclado {
    public static void main(String[] args) {
        Scanner sc = new Scanner("Maria Silva\n30\n");
        String primeiro = sc.next();
        String resto = sc.nextLine();
        int idade = sc.nextInt();
        System.out.println("[" + primeiro + "]");
        System.out.println("[" + resto + "]");
        System.out.println(idade);
    }
}
