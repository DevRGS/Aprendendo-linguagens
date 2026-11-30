// verifica: aula abstratas-e-interfaces, exemplo 4 do Markdown (05-abstratas-e-interfaces.md)
// saida:
// Pato voando
// Pato nadando
// Pato voando
// Avião voando
public class Lagoa {
    public static void main(String[] args) {
        Pato pato = new Pato();
        pato.voar();
        pato.nadar();

        Voador[] voadores = { new Pato(), new Aviao() };
        for (Voador v : voadores) {
            v.voar();
        }
    }
}

interface Voador {
    void voar();
}

interface Nadador {
    void nadar();
}

class Pato implements Voador, Nadador {
    @Override
    public void voar() {
        System.out.println("Pato voando");
    }

    @Override
    public void nadar() {
        System.out.println("Pato nadando");
    }
}

class Aviao implements Voador {
    @Override
    public void voar() {
        System.out.println("Avião voando");
    }
}
