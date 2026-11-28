package br.com.BemEstar;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HistoricoPedido historico = new HistoricoPedido();

        // 1. Pedido cadastrado -> Aguardando pagamento
        Pedido pedido = new Pedido(1001, "Mariana Costa", "Teclado Mecânico + Mouse Sem Fio", 580.00, historico);
        pedido.exibirResumo();

        // Alteração de dados cadastrais (gera snapshot no Memento)
        pedido.atualizarDados("Teclado Mecânico + Mouse Sem Fio + Headset", 830.00);
        pedido.exibirResumo();

        // Desfazendo alteração de dados -> recupera descrição e valor originais
        pedido.desfazerUltimaAlteracao();
        pedido.exibirResumo();

        // Tentativa inválida (não gera registro no histórico)
        pedido.enviar();

        // 2. Pagamento confirmado -> Pago
        pedido.pagar();

        // 3. Pedido enviado -> Enviado
        pedido.enviar();

        // 4. Pedido entregue -> Entregue (estado final)
        pedido.entregar();
        pedido.exibirResumo();

        // Tentativas inválidas em pedido já entregue (não geram histórico)
        pedido.cancelar();
        pedido.atualizarDados("Tentativa de edição", 100.00);

        System.out.println("\n--- Executando operações sucessivas de Desfazer (Memento) ---");
        // Desfaz entrega -> retorna para Enviado
        pedido.desfazerUltimaAlteracao();
        pedido.exibirResumo();

        // Desfaz envio -> retorna para Pago
        pedido.desfazerUltimaAlteracao();
        pedido.exibirResumo();

        // Desfaz pagamento -> retorna para Aguardando pagamento
        pedido.desfazerUltimaAlteracao();
        pedido.exibirResumo();

        // Tentativa de desfazer sem histórico restante
        pedido.desfazerUltimaAlteracao();

        System.out.println("\n--- Validando regras do estado restaurado ('Aguardando pagamento') ---");
        pedido.enviar();   // Deve falhar pois voltou para Aguardando pagamento
        pedido.cancelar(); // Deve funcionar
        pedido.exibirResumo();

        // Tentativa de alterar pedido já cancelado
        pedido.pagar();
    }
}