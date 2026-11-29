package br.com.elevador.apresentacao;

import br.com.elevador.dominio.RequisitarElevador;

public class Usuario {
    private final String nome;
    private final int id;

    public Usuario(String nome, int id) {
        this.nome = nome;
        this.id = id;
    }

    public void selecionarAndar(int andar, RequisitarElevador requisitarElevador) {
        requisitarElevador.requisitarElevador(andar);
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }
}
