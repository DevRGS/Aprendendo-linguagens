// verifica: aula heranca-e-polimorfismo, exemplo 8 do Markdown (04-heranca-e-polimorfismo.md)
// saida:
// Rex foi buscar a bolinha!
// Mimi não busca bolinha.
public class Conversao {
    public static void main(String[] args) {
        Animal[] animais = { new Cachorro("Rex"), new Gato("Mimi") };
        for (Animal a : animais) {
            if (a instanceof Cachorro) {
                Cachorro c = (Cachorro) a;
                c.buscarBolinha();
            } else {
                System.out.println(a.nome + " não busca bolinha.");
            }
        }
    }
}

class Animal {
    protected String nome;

    Animal(String nome) {
        this.nome = nome;
    }
}

class Cachorro extends Animal {
    Cachorro(String nome) {
        super(nome);
    }

    void buscarBolinha() {
        System.out.println(nome + " foi buscar a bolinha!");
    }
}

class Gato extends Animal {
    Gato(String nome) {
        super(nome);
    }
}
