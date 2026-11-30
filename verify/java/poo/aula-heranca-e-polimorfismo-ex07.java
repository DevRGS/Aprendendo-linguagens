// verifica: aula heranca-e-polimorfismo, exemplo 7 do Markdown (04-heranca-e-polimorfismo.md)
// saida:
// Rex faz Au
// Mimi faz Miau
// Bicho faz ...
public class Polimorfismo {
    public static void main(String[] args) {
        Animal[] animais = {
            new Cachorro("Rex"),
            new Gato("Mimi"),
            new Animal("Bicho")
        };
        for (Animal a : animais) {
            System.out.println(a.apresentar());
        }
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
}

class Gato extends Animal {
    Gato(String nome) {
        super(nome);
    }

    @Override
    String som() {
        return "Miau";
    }
}
