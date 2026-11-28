package br.com.BemEstar;

class AguardandoPagamentoState implements EstadoPedido {
    @Override
    public String getNome() {
        return "Aguardando pagamento";
    }

    @Override
    public void pagar(Pedido pedido) {
        pedido.transicionarPara(new PagoState());
        System.out.printf("[Pedido #%d] Pagamento confirmado. Situação atual: '%s'.%n", pedido.getNumero(), pedido.getSituacao());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.printf("[Operação Inválida] O pedido #%d não pode ser enviado pois ainda está aguardando pagamento.%n", pedido.getNumero());
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.printf("[Operação Inválida] O pedido #%d não pode ser entregue antes de ser pago e enviado.%n", pedido.getNumero());
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.transicionarPara(new CanceladoState());
        System.out.printf("[Pedido #%d] Pedido cancelado. Situação atual: '%s'.%n", pedido.getNumero(), pedido.getSituacao());
    }
}