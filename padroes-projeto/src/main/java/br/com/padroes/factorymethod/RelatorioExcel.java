package br.com.padroes.factorymethod;

public class RelatorioExcel implements Relatorio {

    @Override
    public void gerarRelatorio() {
        System.out.println("Gerando relatório em Excel...");
    }
    
}
