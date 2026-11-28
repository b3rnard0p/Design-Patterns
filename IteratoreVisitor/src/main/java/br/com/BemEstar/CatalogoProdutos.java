package br.com.BemEstar;

import java.util.ArrayList;
import java.util.List;

class CatalogoProdutos implements AgregadoProdutos {
    // Estrutura interna encapsulada; o cliente percorre apenas via Iterator
    private final List<Produto> armazenamento = new ArrayList<>();

    public void cadastrarProduto(Produto produto) {
        armazenamento.add(produto);
    }

    @Override
    public ProdutoIterator criarIterator() {
        return new CatalogoIterator(armazenamento);
    }
}