package br.com.BemEstar;

interface ProdutoVisitor<T> {
    T visitarEletronico(Eletronico eletronico);
    T visitarAlimento(Alimento alimento);
    T visitarVestuario(Vestuario vestuario);
}
