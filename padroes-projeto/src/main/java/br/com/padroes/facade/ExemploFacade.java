package br.com.padroes.facade;

public class ExemploFacade {

    public static void main(String[] args) {
        System.out.println("=== Exemplo: Facade - Home Theater ===");

        HomeTheaterFacade homeTheater = new HomeTheaterFacade();

        homeTheater.assistirFilme("Interestelar");

        System.out.println();

        homeTheater.encerrarFilme();
    }
}
