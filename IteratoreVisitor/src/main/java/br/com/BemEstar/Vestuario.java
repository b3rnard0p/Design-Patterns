package br.com.BemEstar;

class Vestuario extends Produto {
    private final String tamanho;
    private final String material;

    public Vestuario(String codigo, String nome, double preco, String tamanho, String material) {
        super(codigo, nome, preco);
        this.tamanho = tamanho;
        this.material = material;
    }

    public String getTamanho() {
        return tamanho;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public <T> T aceitar(ProdutoVisitor<T> visitor) {
        return visitor.visitarVestuario(this);
    }
}