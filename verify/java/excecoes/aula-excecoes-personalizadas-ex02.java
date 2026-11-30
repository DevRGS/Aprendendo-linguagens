// verifica: aula excecoes-personalizadas, exemplo 2 do Markdown (04-excecoes-personalizadas.md)
// saida:
// Estoque insuficiente de caneta
// Disponível: 10
public class Loja {
    public static void main(String[] args) {
        try {
            vender("caneta", 15, 10);
        } catch (EstoqueInsuficienteException e) {
            System.out.println(e.getMessage());
            System.out.println("Disponível: " + e.getDisponivel());
        }
    }

    static void vender(String produto, int pedido, int estoque) throws EstoqueInsuficienteException {
        if (pedido > estoque) {
            throw new EstoqueInsuficienteException(produto, estoque);
        }
        System.out.println("Vendido: " + pedido + " " + produto);
    }
}

class EstoqueInsuficienteException extends Exception {
    private final int disponivel;

    EstoqueInsuficienteException(String produto, int disponivel) {
        super("Estoque insuficiente de " + produto);
        this.disponivel = disponivel;
    }

    int getDisponivel() {
        return disponivel;
    }
}
