package br.com.BemEstar;

class Alimento extends Produto {
    private final String dataValidade;
    private final double peso;

    public Alimento(String codigo, String nome, double preco, String dataValidade, double peso) {
        super(codigo, nome, preco);
        this.dataValidade = dataValidade;
        this.peso = peso;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public double getPeso() {
        return peso;
    }

    @Override
    public <T> T aceitar(ProdutoVisitor<T> visitor) {
        return visitor.visitarAlimento(this);
    }
}
