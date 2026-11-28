package br.com.BemEstar;

class Pedido {
    private int numero;
    private String cliente;
    private String descricaoProdutos;
    private double valorTotal;
    private EstadoPedido estado;
    private final HistoricoPedido historico;

    public Pedido(
            int numero,
            String cliente,
            String descricaoProdutos,
            double valorTotal,
            HistoricoPedido historico
    ) {
        this.numero = numero;
        this.cliente = cliente;
        this.descricaoProdutos = descricaoProdutos;
        this.valorTotal = valorTotal;
        this.estado = new AguardandoPagamentoState();
        this.historico = historico;
        System.out.printf("[Pedido #%d] Criado para %s. Situação inicial: '%s'.%n", this.numero, this.cliente, getSituacao());
    }

    public int getNumero() {
        return numero;
    }

    public String getSituacao() {
        return estado.getNome();
    }

    public PedidoMemento criarMemento() {
        return new PedidoMemento(numero, cliente, descricaoProdutos, valorTotal, estado);
    }

    public void restaurarMemento(PedidoMemento memento) {
        this.numero = memento.getNumero();
        this.cliente = memento.getCliente();
        this.descricaoProdutos = memento.getDescricaoProdutos();
        this.valorTotal = memento.getValorTotal();
        this.estado = memento.getEstado();
    }

    public void transicionarPara(EstadoPedido novoEstado) {
        historico.registrar(criarMemento());
        this.estado = novoEstado;
    }

    public void atualizarDados(String novaDescricao, double novoValor) {
        if (!(estado instanceof AguardandoPagamentoState)) {
            System.out.printf(
                    "[Operação Inválida] Não é possível alterar itens/valor do pedido #%d na situação '%s'.%n",
                    numero,
                    getSituacao()
            );
            return;
        }
        historico.registrar(criarMemento());
        this.descricaoProdutos = novaDescricao;
        this.valorTotal = novoValor;
        System.out.printf("[Pedido #%d] Dados atualizados: '%s' (R$ %.2f).%n", numero, descricaoProdutos, valorTotal);
    }

    public void pagar() {
        estado.pagar(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void entregar() {
        estado.entregar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public void desfazerUltimaAlteracao() {
        historico.desfazer(this);
    }

    public void exibirResumo() {
        System.out.printf(
                "-> Pedido #%d | Cliente: %s | Itens: %s | Valor: R$ %.2f | Situação: [%s]%n",
                numero,
                cliente,
                descricaoProdutos,
                valorTotal,
                getSituacao()
        );
    }
}