package br.com.padroes.facade;

class Amplificador {
    public void ligar() {
        System.out.println("[Amplificador] Ligando o amplificador...");
    }

    public void definirVolume(int volume) {
        System.out.println("[Amplificador] Volume definido para: " + volume);
    }

    public void desligar() {
        System.out.println("[Amplificador] Desligando o amplificador...");
    }
}
