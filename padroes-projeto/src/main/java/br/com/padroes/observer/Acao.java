package br.com.padroes.observer;

import java.util.ArrayList;
import java.util.List;

class Acao {
    private final String nome;
    private double preco;
    private final List<Observer> observadores = new ArrayList<>();

    public Acao(String nome, double precoInicial) {
        this.nome = nome;
        this.preco = precoInicial;
    }

    public void inscrever(Observer observer) {
        observadores.add(observer);
    }

    public void desinscrever(Observer observer) {
        observadores.remove(observer);
    }

    public void setPreco(double novoPreco) {
        this.preco = novoPreco;
        System.out.println("\n[Acao] " + nome + " mudou para R$ " + novoPreco);
        notificarObservadores();
    }

    private void notificarObservadores() {
        for (Observer observer : observadores) {
            observer.atualizar(preco);
        }
    }
}
