package br.com.padroes.singleton;

public class Conexao {

    private String url;
    private static Conexao instancia;

    private Conexao() {
        this.url = "url-de-conexao";
    }

    public static Conexao getInstancia() {
        if (instancia == null) {
            instancia = new Conexao();
        }
        return instancia;
    }

    public String getUrl() {
        return url;
    }
}
