package br.com.padroes.observer;

class PainelWeb implements Observer {
    @Override
    public void atualizar(double novoPreco) {
        System.out.println("[Painel Web] Atualizando gráfico! Novo preço: R$ " + novoPreco);
    }
}
