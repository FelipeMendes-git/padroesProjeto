package br.com.padroes.strategy;

public class pagamentoPix implements estrategiaPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento via Pix: " + valor * 0.95);
    }
    
}
