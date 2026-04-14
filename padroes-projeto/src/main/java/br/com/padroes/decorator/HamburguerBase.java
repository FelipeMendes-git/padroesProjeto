package br.com.padroes.decorator;

class HamburguerBase implements Hamburguer {
    @Override
    public String getDescricao() {
        return "Hambúrguer";
    }

    @Override
    public double getPreco() {
        return 15.0;
    }
}
