package HerancaRelacionamento_B;

public class Cliente {
    private String nome;
    private String cpf;
    private Pedido[] pedidos;
    private int totalPedidos;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.pedidos = new Pedido[100];
        this.totalPedidos = 0;
    }

    public void fazerPedido(Pedido pedido) {
        pedidos[totalPedidos++] = pedido;
    }

    public String getNome() {
        return nome;
    }

    public Pedido[] getPedidos() {
        return pedidos;
    }

    public int getTotalPedidos() {
        return totalPedidos;
    }
}
