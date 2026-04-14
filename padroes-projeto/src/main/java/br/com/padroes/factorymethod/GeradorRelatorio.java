package br.com.padroes.factorymethod;

abstract class GeradorRelatorio {
    public void gerar() {
        Relatorio relatorio = criarRelatorio();
        relatorio.gerarRelatorio();
    }

    protected abstract Relatorio criarRelatorio();
}
