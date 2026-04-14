package br.com.padroes.adapter;

public class ExemploAdapter {

    public static void main(String[] args) {
        System.out.println("=== Exemplo: Adapter - Frete ===");

        CalculadorFrete calculador = new FreteAdapter();

        double custo = calculador.calcular(10.0, 200.0);
        System.out.println("Custo do frete: R$ " + custo);

        System.out.println("---");

        double custo2 = calculador.calcular(5.0, 50.0);
        System.out.println("Custo do frete: R$ " + custo2);
    }
}
