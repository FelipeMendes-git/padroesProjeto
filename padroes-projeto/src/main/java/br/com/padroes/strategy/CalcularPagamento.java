package br.com.padroes.strategy;

public class CalcularPagamento {
    private estrategiaPagamento estrategia;

    public CalcularPagamento(estrategiaPagamento estrategia) {
        this.estrategia = estrategia;
    }

    public void calcular(double valor) {
        estrategia.pagar(valor);
    }
}
