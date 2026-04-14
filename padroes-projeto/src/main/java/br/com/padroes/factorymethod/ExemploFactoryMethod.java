package br.com.padroes.factorymethod;


public class ExemploFactoryMethod {

    public static void main(String[] args) {
        System.out.println("=== Exemplo: Factory Method ===");

        GeradorRelatorio geradorPDF = new GeradorRelatorioPDF();
        geradorPDF.gerar();

        System.out.println("---");

        GeradorRelatorio geradorHTML = new GeradorRelatorioHTML();
        geradorHTML.gerar();

        System.out.println("---");

        GeradorRelatorio geradorExcel = new GeradorRelatorioExcel();
        geradorExcel.gerar();
    }
}
