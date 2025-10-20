package HerancaRelacionamento_B;

public class Pedido {
    private int numero;
    private String data;
    private double valorTotal;
    private Cliente cliente;
    private Vendedor vendedor;

    public Pedido(int numero, String data, double valorTotal, Cliente cliente, Vendedor vendedor) {
        this.numero = numero;
        this.data = data;
        this.valorTotal = valorTotal;
        this.cliente = cliente;
        this.vendedor = vendedor;
        cliente.fazerPedido(this);
        vendedor.emitirPedido(this);
    }

    public int getNumero() {
        return numero;
    }

    public String getData() {
        return data;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }
}
