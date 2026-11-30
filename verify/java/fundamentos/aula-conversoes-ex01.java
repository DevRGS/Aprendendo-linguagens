// verifica: aula conversoes, exemplo 1 do Markdown (02-conversoes.md)
// saida:
// 42
// 42.0
public class Alargamento {
    public static void main(String[] args) {
        int inteiro = 42;
        long grande = inteiro;
        double decimal = inteiro;
        System.out.println(grande);
        System.out.println(decimal);
    }
}
