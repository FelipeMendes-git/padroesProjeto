package br.com.padroes.observer;

public class ExemploObserver {

    public static void main(String[] args) {
        System.out.println("=== Exemplo: Observer - Home Broker ===");

        Acao acaoEmpresaX = new Acao("Empresa X", 50.00);

        AppCelular app = new AppCelular();
        PainelWeb painel = new PainelWeb();

        acaoEmpresaX.inscrever(app);
        acaoEmpresaX.inscrever(painel);

        acaoEmpresaX.setPreco(52.30);
        acaoEmpresaX.setPreco(48.75);

        System.out.println("\n[Sistema] App celular saiu do monitoramento.");
        acaoEmpresaX.desinscrever(app);

        acaoEmpresaX.setPreco(55.00);
    }
}
