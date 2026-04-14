package br.com.padroes.singleton;

public class exemplo {
    public static void main(String[] args) {
        Conexao conexao1 = Conexao.getInstancia();
        Conexao conexao2 = Conexao.getInstancia();

        System.out.println(conexao1.getUrl());
        System.out.println(conexao2.getUrl());
    }
}
