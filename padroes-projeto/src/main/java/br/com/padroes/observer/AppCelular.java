package br.com.padroes.observer;

class AppCelular implements Observer {
    @Override
    public void atualizar(double novoPreco) {
        System.out.println("[App Celular] Notificação recebida! Novo preço: R$ " + novoPreco);
    }
}
