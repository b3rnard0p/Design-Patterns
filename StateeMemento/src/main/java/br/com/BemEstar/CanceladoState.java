package br.com.BemEstar;

class CanceladoState implements EstadoPedido {
    @Override
    public String getNome() {
        return "Cancelado";
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.printf("[Operação Inválida] Pedido #%d está cancelado e não permite novas alterações.%n", pedido.getNumero());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.printf("[Operação Inválida] Pedido #%d está cancelado e não permite novas alterações.%n", pedido.getNumero());
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.printf("[Operação Inválida] Pedido #%d está cancelado e não permite novas alterações.%n", pedido.getNumero());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.printf("[Operação Inválida] Pedido #%d já está cancelado.%n", pedido.getNumero());
    }
}