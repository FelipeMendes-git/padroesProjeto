package br.com.padroes.strategy;

public class pagamentoCredito implements estrategiaPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento via Cartão de Crédito: " + valor * 1.05);
    }
    
}
