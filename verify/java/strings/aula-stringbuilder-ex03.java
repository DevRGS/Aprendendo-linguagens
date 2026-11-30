// verifica: aula stringbuilder, exemplo 3 do Markdown (03-stringbuilder.md)
// saida:
// cba!
// Nome: Ana | Idade: 30
public class Encadear {
    public static void main(String[] args) {
        String texto = new StringBuilder("abc").reverse().append("!").toString();
        System.out.println(texto);

        StringBuilder linha = new StringBuilder();
        linha.append("Nome: ").append("Ana").append(" | Idade: ").append(30);
        System.out.println(linha);
    }
}
