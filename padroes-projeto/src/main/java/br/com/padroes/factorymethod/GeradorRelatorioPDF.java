package br.com.padroes.factorymethod;

class GeradorRelatorioPDF extends GeradorRelatorio {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioPDF();
    }
}
