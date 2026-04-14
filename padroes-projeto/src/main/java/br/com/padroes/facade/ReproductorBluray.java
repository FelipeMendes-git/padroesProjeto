package br.com.padroes.facade;

class ReproductorBluray {
    public void ligar() {
        System.out.println("[Bluray] Ligando o reprodutor de Bluray...");
    }

    public void reproduzir(String filme) {
        System.out.println("[Bluray] Reproduzindo: " + filme);
    }

    public void desligar() {
        System.out.println("[Bluray] Desligando o reprodutor de Bluray...");
    }
}
