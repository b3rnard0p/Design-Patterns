package br.com.BemEstar;

class PedidoMemento {
    private final int numero;
    private final String cliente;
    private final String descricaoProdutos;
    private final double valorTotal;
    private final EstadoPedido estado;

    public PedidoMemento(
            int numero,
            String cliente,
            String descricaoProdutos,
            double valorTotal,
            EstadoPedido estado
    ) {
        this.numero = numero;
        this.cliente = cliente;
        this.descricaoProdutos = descricaoProdutos;
        this.valorTotal = valorTotal;
        this.estado = estado;
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public String getDescricaoProdutos() {
        return descricaoProdutos;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public EstadoPedido getEstado() {
        return estado;
    }
}