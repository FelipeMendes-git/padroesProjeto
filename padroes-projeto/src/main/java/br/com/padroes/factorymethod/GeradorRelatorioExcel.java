package br.com.padroes.factorymethod;

class GeradorRelatorioExcel extends GeradorRelatorio {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioExcel();
    }
}
