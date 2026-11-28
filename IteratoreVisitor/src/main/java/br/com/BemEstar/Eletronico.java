package br.com.BemEstar;

class Eletronico extends Produto {
    private final String marca;
    private final int tempoGarantia;

    public Eletronico(String codigo, String nome, double preco, String marca, int tempoGarantia) {
        super(codigo, nome, preco);
        this.marca = marca;
        this.tempoGarantia = tempoGarantia;
    }

    public String getMarca() {
        return marca;
    }

    public int getTempoGarantia() {
        return tempoGarantia;
    }

    @Override
    public <T> T aceitar(ProdutoVisitor<T> visitor) {
        return visitor.visitarEletronico(this);
    }
}