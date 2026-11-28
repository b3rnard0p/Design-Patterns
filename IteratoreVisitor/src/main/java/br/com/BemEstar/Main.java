package br.com.BemEstar;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CatalogoProdutos catalogo = new CatalogoProdutos();
        catalogo.cadastrarProduto(new Eletronico("E01", "Notebook Pro", 4000.00, "Dell", 24));
        catalogo.cadastrarProduto(new Alimento("A01", "Café Especial Torrado", 40.00, "15/08/2027", 0.50));
        catalogo.cadastrarProduto(new Vestuario("V01", "Jaqueta Corta-Vento", 250.00, "G", "Poliéster"));

        RelatorioProdutoVisitor relatorioVisitor = new RelatorioProdutoVisitor();
        CalculadoraImpostoVisitor impostoVisitor = new CalculadoraImpostoVisitor();
        CalculadoraDescontoVisitor descontoVisitor = new CalculadoraDescontoVisitor();

        System.out.println("=== RELATÓRIO GERAL DE PRODUTOS ===");
        ProdutoIterator iterador = catalogo.criarIterator();
        double totalImpostos = 0.0;
        double totalDescontos = 0.0;

        while (iterador.temProximo()) {
            Produto produto = iterador.proximo();
            System.out.println(produto.aceitar(relatorioVisitor));
            totalImpostos += produto.aceitar(impostoVisitor);
            totalDescontos += produto.aceitar(descontoVisitor);
        }

        System.out.printf("Total de Impostos do Catálogo: R$ %.2f%n", totalImpostos);
        System.out.printf("Total de Descontos do Catálogo: R$ %.2f%n", totalDescontos);
    }
}