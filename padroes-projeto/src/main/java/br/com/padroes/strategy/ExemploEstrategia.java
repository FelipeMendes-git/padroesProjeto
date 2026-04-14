package br.com.padroes.strategy;

public class ExemploEstrategia {
    public static void main(String[] args) {
        CalcularPagamento calcularPagamento = new CalcularPagamento(new pagamentoPix());
        calcularPagamento.calcular(100.0);

        calcularPagamento = new CalcularPagamento(new pagamentoCredito());
        calcularPagamento.calcular(100.0);

        calcularPagamento = new CalcularPagamento(new pagamanetoPayPal());
        calcularPagamento.calcular(100.0);
    }
    
}
