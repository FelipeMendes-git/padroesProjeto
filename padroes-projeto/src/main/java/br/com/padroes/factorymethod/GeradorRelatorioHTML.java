package br.com.padroes.factorymethod;

class GeradorRelatorioHTML extends GeradorRelatorio {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioHTML();
    }
}
