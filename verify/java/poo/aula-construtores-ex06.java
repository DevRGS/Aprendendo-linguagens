// verifica: aula construtores, exemplo 6 do Markdown (02-construtores.md)
// saida:
// Fusca 2024
public class Teste {
    public static void main(String[] args) {
        Carro c = new Carro("Fusca");
        System.out.println(c.modelo + " " + c.ano);
    }
}

class Carro {
    String modelo;
    int ano;

    Carro(String modelo) {
        this.modelo = modelo;
        ano = 2024;
    }
}
