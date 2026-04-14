package br.com.padroes.decorator;

public class ExemploDecorator {

    public static void main(String[] args) {
        System.out.println("=== Exemplo: Decorator - Lanchonete ===");

        Hamburguer base = new HamburguerBase();
        System.out.println(base.getDescricao() + " - R$ " + base.getPreco());

        Hamburguer comBacon = new Bacon(base);
        System.out.println(comBacon.getDescricao() + " - R$ " + comBacon.getPreco());

        Hamburguer comBaconEQueijo = new Queijo(comBacon);
        System.out.println(comBaconEQueijo.getDescricao() + " - R$ " + comBaconEQueijo.getPreco());

        Hamburguer completo = new Ovo(comBaconEQueijo);
        System.out.println(completo.getDescricao() + " - R$ " + completo.getPreco());
    }
}
