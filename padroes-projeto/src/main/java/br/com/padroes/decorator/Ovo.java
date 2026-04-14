package br.com.padroes.decorator;

class Ovo extends HamburguerDecorator {
    public Ovo(Hamburguer hamburguer) {
        super(hamburguer);
    }

    @Override
    public String getDescricao() {
        return hamburguer.getDescricao() + " + Ovo";
    }

    @Override
    public double getPreco() {
        return hamburguer.getPreco() + 2.0;
    }
}
