package br.com.padroes.strategy;

public class pagamanetoPayPal implements estrategiaPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento via PayPal: " + valor);
    }

}