// verifica: aula encapsulamento, exemplo 4 do Markdown (03-encapsulamento.md)
// saida:
// Idade inválida: -5
// Ana, 20, ativa: true
public class GettersESetters {
    public static void main(String[] args) {
        Pessoa p = new Pessoa("Ana");
        p.setIdade(-5);
        p.setIdade(20);
        p.setAtiva(true);
        System.out.println(p.getNome() + ", " + p.getIdade() + ", ativa: " + p.isAtiva());
    }
}

class Pessoa {
    private String nome;
    private int idade;
    private boolean ativa;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade < 0) {
            System.out.println("Idade inválida: " + idade);
            return;
        }
        this.idade = idade;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }
}
