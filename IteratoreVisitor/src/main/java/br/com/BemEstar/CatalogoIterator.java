package br.com.BemEstar;

import java.util.List;
import java.util.NoSuchElementException;

class CatalogoIterator implements ProdutoIterator {
    private final List<Produto> itens;
    private int posicao = 0;

    public CatalogoIterator(List<Produto> itens) {
        this.itens = itens;
    }

    @Override
    public boolean temProximo() {
        return posicao < itens.size();
    }

    @Override
    public Produto proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Não há mais produtos no catálogo.");
        }
        return itens.get(posicao++);
    }
}