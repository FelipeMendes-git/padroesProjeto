package br.com.padroes.factorymethod;

public class RelatorioPDF implements Relatorio {

    @Override
    public void gerarRelatorio() {
        System.out.println("Gerando relatório em PDF...");
    }
    
}
