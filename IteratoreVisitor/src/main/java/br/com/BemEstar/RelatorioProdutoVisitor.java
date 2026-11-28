package br.com.BemEstar;

class RelatorioProdutoVisitor implements ProdutoVisitor<String> {
    private final CalculadoraImpostoVisitor calcImposto = new CalculadoraImpostoVisitor();
    private final CalculadoraDescontoVisitor calcDesconto = new CalculadoraDescontoVisitor();

    private String formatarBloco(Produto produto, String detalhesEspecificos) {
        double imposto = produto.aceitar(calcImposto);
        double desconto = produto.aceitar(calcDesconto);

        return String.format(
                "[%s] %s (%s)%n" +
                        "  Detalhes: %s%n" +
                        "  Preço Original: R$ %.2f | Imposto: R$ %.2f | Desconto: R$ %.2f",
                produto.getCodigo(),
                produto.getNome(),
                produto.getClass().getSimpleName(),
                detalhesEspecificos,
                produto.getPreco(),
                imposto,
                desconto
        );
    }

    @Override
    public String visitarEletronico(Eletronico eletronico) {
        String detalhes = String.format(
                "Marca: %s | Garantia: %d meses",
                eletronico.getMarca(),
                eletronico.getTempoGarantia()
        );
        return formatarBloco(eletronico, detalhes);
    }

    @Override
    public String visitarAlimento(Alimento alimento) {
        String detalhes = String.format(
                "Validade: %s | Peso: %.2f kg",
                alimento.getDataValidade(),
                alimento.getPeso()
        );
        return formatarBloco(alimento, detalhes);
    }

    @Override
    public String visitarVestuario(Vestuario vestuario) {
        String detalhes = String.format(
                "Tamanho: %s | Material: %s",
                vestuario.getTamanho(),
                vestuario.getMaterial()
        );
        return formatarBloco(vestuario, detalhes);
    }
}