// verifica: aula heranca-e-polimorfismo, exemplo 1 do Markdown (04-heranca-e-polimorfismo.md)
// saida:
// Rex faz Au
// Rex foi buscar a bolinha!
public class PetShop {
    public static void main(String[] args) {
        Cachorro rex = new Cachorro("Rex");
        System.out.println(rex.apresentar());
        rex.buscarBolinha();
    }
}

class Animal {
    protected String nome;

    Animal(String nome) {
        this.nome = nome;
    }

    String som() {
        return "...";
    }

    String apresentar() {
        return nome + " faz " + som();
    }
}

class Cachorro extends Animal {
    Cachorro(String nome) {
        super(nome);
    }

    @Override
    String som() {
        return "Au";
    }

    void buscarBolinha() {
        System.out.println(nome + " foi buscar a bolinha!");
    }
}
