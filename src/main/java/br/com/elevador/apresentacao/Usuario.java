package br.com.elevador.apresentacao;

import br.com.elevador.dominio.DirecaoElevador;

public class Usuario {
    private final String nome;
    private final PainelComandos painel;

    public Usuario(String nome, PainelComandos painel) {
        this.nome = nome;
        this.painel = painel;
    }

    public void selecionarAndar(int andar) {
        painel.requisitarElevador(andar);
    }

    public void chamarElevador(int andar, DirecaoElevador direcao) {
        painel.chamarElevador(andar, direcao);
    }

    public String getNome() {
        return nome;
    }
}
