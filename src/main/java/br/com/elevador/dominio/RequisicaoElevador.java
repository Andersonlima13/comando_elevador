package br.com.elevador.dominio;

public class RequisicaoElevador {
    private final int andar;
    private final DirecaoElevador direcao;

    public RequisicaoElevador(int andar, DirecaoElevador direcao) {
        this.andar = andar;
        this.direcao = direcao;
    }

    public int getAndar() {
        return andar;
    }

    public DirecaoElevador getDirecao() {
        return direcao;
    }

    @Override
    public String toString() {
        return "andar=" + andar + ", direcao=" + direcao;
    }
}
