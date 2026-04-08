package model;

import interfaces.Observer;

public class ClienteInteressado implements Observer {
    private String nome;

    public ClienteInteressado(String nome) {
        this.nome = nome;
    }

    @Override
    public void update(String novoProduto) {
        System.out.println(nome + " foi avisado sobre o novo produto: " + novoProduto);
    }
}
