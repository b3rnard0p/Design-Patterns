package br.com.BemEstar;

class EnviadoState implements EstadoPedido {
    @Override
    public String getNome() {
        return "Enviado";
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.printf("[Operação Inválida] O pedido #%d já foi pago e encontra-se em transporte.%n", pedido.getNumero());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.printf("[Operação Inválida] O pedido #%d já foi enviado anteriormente.%n", pedido.getNumero());
    }

    @Override
    public void entregar(Pedido pedido) {
        pedido.transicionarPara(new EntregueState());
        System.out.printf("[Pedido #%d] Entrega confirmada. Situação atual: '%s'.%n", pedido.getNumero(), pedido.getSituacao());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.printf("[Operação Inválida] O pedido #%d já foi enviado e não pode mais ser cancelado pelo fluxo normal.%n", pedido.getNumero());
    }
}