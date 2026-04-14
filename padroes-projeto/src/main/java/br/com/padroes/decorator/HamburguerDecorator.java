package br.com.padroes.decorator;

abstract class HamburguerDecorator implements Hamburguer {
    protected final Hamburguer hamburguer;

    protected HamburguerDecorator(Hamburguer hamburguer) {
        this.hamburguer = hamburguer;
    }

    @Override
    public String getDescricao() {
        return hamburguer.getDescricao();
    }

    @Override
    public double getPreco() {
        return hamburguer.getPreco();
    }
}
