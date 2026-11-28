package br.com.BemEstar;

class PagoState implements EstadoPedido {
    @Override
    public String getNome() {
        return "Pago";
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.printf("[Operação Inválida] O pagamento do pedido #%d já foi confirmado anteriormente.%n", pedido.getNumero());
    }

    @Override
    public void enviar(Pedido pedido) {
        pedido.transicionarPara(new EnviadoState());
        System.out.printf("[Pedido #%d] Pedido enviado para transporte. Situação atual: '%s'.%n", pedido.getNumero(), pedido.getSituacao());
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.printf("[Operação Inválida] O pedido #%d já está pago, mas precisa ser enviado antes da entrega.%n", pedido.getNumero());
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.transicionarPara(new CanceladoState());
        System.out.printf("[Pedido #%d] Pedido pago foi cancelado (estorno iniciado). Situação atual: '%s'.%n", pedido.getNumero(), pedido.getSituacao());
    }
}