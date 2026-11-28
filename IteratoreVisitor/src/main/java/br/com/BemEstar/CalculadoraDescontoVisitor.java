package br.com.BemEstar;

class CalculadoraDescontoVisitor implements ProdutoVisitor<Double> {
    @Override
    public Double visitarEletronico(Eletronico eletronico) {
        return eletronico.getPreco() * 0.10; // 10%
    }

    @Override
    public Double visitarAlimento(Alimento alimento) {
        return alimento.getPreco() * 0.05; // 5%
    }

    @Override
    public Double visitarVestuario(Vestuario vestuario) {
        return vestuario.getPreco() * 0.20; // 20%
    }
}
