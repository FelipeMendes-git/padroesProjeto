package br.com.padroes.facade;

class HomeTheaterFacade {
    private final TV tv = new TV();
    private final Amplificador amplificador = new Amplificador();
    private final ReproductorBluray bluray = new ReproductorBluray();
    private final Luzes luzes = new Luzes();

    public void assistirFilme(String filme) {
        System.out.println("--- Preparando o Home Theater para assistir ao filme ---");
        luzes.apagar();
        tv.ligar();
        amplificador.ligar();
        amplificador.definirVolume(15);
        bluray.ligar();
        bluray.reproduzir(filme);
        System.out.println("--- Aproveite o filme! ---");
    }

    public void encerrarFilme() {
        System.out.println("--- Encerrando o Home Theater ---");
        bluray.desligar();
        amplificador.desligar();
        tv.desligar();
        luzes.acender();
        System.out.println("--- Sistema desligado. ---");
    }
}
