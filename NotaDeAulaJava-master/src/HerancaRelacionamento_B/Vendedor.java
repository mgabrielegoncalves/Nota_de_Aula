package HerancaRelacionamento_B;

public class Vendedor {
    private String nome;
    private String matricula;
    private Pedido[] pedidosEmitidos;
    private int totalPedidos;

    public Vendedor(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.pedidosEmitidos = new Pedido[100];
        this.totalPedidos = 0;
    }

    public void emitirPedido(Pedido pedido) {
        pedidosEmitidos[totalPedidos++] = pedido;
    }

    public String getNome() {
        return nome;
    }

    public Pedido[] getPedidosEmitidos() {
        return pedidosEmitidos;
    }

    public int getTotalPedidos() {
        return totalPedidos;
    }
}
