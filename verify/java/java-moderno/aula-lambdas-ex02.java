// verifica: aula lambdas, exemplo 2 do Markdown (01-lambdas.md)
// saida:
// 7
// 12
public class Comparacao {
    public static void main(String[] args) {
        Operacao soma = new Soma();
        Operacao multiplicacao = (a, b) -> a * b;

        System.out.println(soma.aplicar(3, 4));
        System.out.println(multiplicacao.aplicar(3, 4));
    }
}

@FunctionalInterface
interface Operacao {
    int aplicar(int a, int b);
}

class Soma implements Operacao {
    @Override
    public int aplicar(int a, int b) {
        return a + b;
    }
}
