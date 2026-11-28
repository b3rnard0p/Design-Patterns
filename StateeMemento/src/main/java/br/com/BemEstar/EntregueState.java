package br.com.BemEstar;

class EntregueState implements EstadoPedido {
    @Override
    public String getNome() {
        return "Entregue";
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.printf("[Operação Inválida] Pedido #%d já foi entregue e não permite novas alterações.%n", pedido.getNumero());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.printf("[Operação Inválida] Pedido #%d já foi entregue e não permite novas alterações.%n", pedido.getNumero());
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.printf("[Operação Inválida] Pedido #%d já consta como entregue.%n", pedido.getNumero());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.printf("[Operação Inválida] Pedido #%d já foi entregue e não pode ser cancelado.%n", pedido.getNumero());
    }
}