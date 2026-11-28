package br.com.BemEstar;

interface EstadoPedido {
    String getNome();
    void pagar(Pedido pedido);
    void enviar(Pedido pedido);
    void entregar(Pedido pedido);
    void cancelar(Pedido pedido);
}