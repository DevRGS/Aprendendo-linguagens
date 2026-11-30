// verifica: aula heranca-e-polimorfismo, exemplo 4 do Markdown (04-heranca-e-polimorfismo.md)
// saida:
// Gato Mimi
// Meu gato: Gato Mimi
public class ToStringProprio {
    public static void main(String[] args) {
        Gato mimi = new Gato("Mimi");
        System.out.println(mimi);
        System.out.println("Meu gato: " + mimi);
    }
}

class Gato {
    private String nome;

    Gato(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Gato " + nome;
    }
}
