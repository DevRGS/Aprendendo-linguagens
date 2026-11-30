// verifica: aula operadores, exemplo 6 do Markdown (03-operadores.md)
// saida:
// false
// true
// true
public class Logicos {
    public static void main(String[] args) {
        int idade = 20;
        boolean temIngresso = false;

        System.out.println(idade >= 18 && temIngresso);
        System.out.println(idade >= 18 || temIngresso);
        System.out.println(!temIngresso);
    }
}
