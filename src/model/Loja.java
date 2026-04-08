package model;

import interfaces.Observer;

import java.util.List;
import java.util.ArrayList;

public class Loja {
    private List<Observer> clientesInteressados = new ArrayList<>();
    private String nomeLoja;

    public Loja(String nomeLoja) {
        this.nomeLoja = nomeLoja;
    }

    public void adicionarCliente(Observer observer) {
        clientesInteressados.add(observer);
    }

    public void removerCliente(Observer observer) {
        clientesInteressados.remove(observer);
    }

    public void publicarProduto(String produto) {
        System.out.println("\n" + nomeLoja + "Anunciou : " + produto);
        notificarClientes(produto);

    }

    public void notificarClientes(String produto) {
        for (Observer observer : clientesInteressados) {
            observer.update(produto);
        }
    }
}
