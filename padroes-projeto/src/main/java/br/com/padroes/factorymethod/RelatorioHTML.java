package br.com.padroes.factorymethod;

public class RelatorioHTML implements Relatorio {

    @Override
    public void gerarRelatorio() {
        System.out.println("Gerando relatório em HTML...");
    }
    
}
