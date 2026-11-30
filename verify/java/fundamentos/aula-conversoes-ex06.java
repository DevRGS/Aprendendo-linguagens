// verifica: aula conversoes, exemplo 6 do Markdown (02-conversoes.md)
// saida:
// 43
// 15.0
public class Converter {
    public static void main(String[] args) {
        int idade = Integer.parseInt("42");
        double nota = Double.parseDouble("7.5");
        System.out.println(idade + 1);
        System.out.println(nota * 2);
    }
}
