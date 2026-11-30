// verifica: aula operadores, exemplo 9 do Markdown (03-operadores.md)
// saida:
// 33
// 123
// Total: 12
// Total: 3
public class Concatenacao {
    public static void main(String[] args) {
        System.out.println(1 + 2 + "3");
        System.out.println("1" + 2 + 3);
        System.out.println("Total: " + 1 + 2);
        System.out.println("Total: " + (1 + 2));
    }
}
