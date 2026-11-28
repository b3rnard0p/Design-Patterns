package br.com.BemEstar;

import java.util.ArrayDeque;
import java.util.Deque;

class HistoricoPedido {
    private final Deque<PedidoMemento> pilha = new ArrayDeque<>();

    public void registrar(PedidoMemento memento) {
        pilha.push(memento);
    }

    public boolean desfazer(Pedido pedido) {
        if (pilha.isEmpty()) {
            System.out.println("[Histórico] Não existem versões anteriores disponíveis para desfazer.");
            return false;
        }
        PedidoMemento mementoAnterior = pilha.pop();
        pedido.restaurarMemento(mementoAnterior);
        System.out.printf(
                "[Histórico] Alteração desfeita. Pedido #%d retornou para: '%s'.%n",
                pedido.getNumero(),
                pedido.getSituacao()
        );
        return true;
    }
}