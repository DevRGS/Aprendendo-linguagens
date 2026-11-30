// verifica: aula classes-e-objetos, exemplo 4 do Markdown (01-classes-e-objetos.md)
// saida:
// Bia
// true
// false
public class Referencias {
    public static void main(String[] args) {
        Pessoa a = new Pessoa();
        a.nome = "Ana";

        Pessoa b = a;
        b.nome = "Bia";

        System.out.println(a.nome);
        System.out.println(a == b);

        Pessoa c = new Pessoa();
        c.nome = "Bia";
        System.out.println(b == c);
    }
}

class Pessoa {
    String nome;
}
