package br.com.elevador.dominio;

public class RequisicaoElevador {
    private final int andar;
    private final DirecaoElevador direcao;
    private final String nomeUsuario;

    public RequisicaoElevador(int andar, DirecaoElevador direcao) {
        this(andar, direcao, null);
    }

    public RequisicaoElevador(int andar, DirecaoElevador direcao, String nomeUsuario) {
        this.andar = andar;
        this.direcao = direcao;
        this.nomeUsuario = nomeUsuario;
    }

    public int getAndar() {
        return andar;
    }

    public DirecaoElevador getDirecao() {
        return direcao;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    @Override
    public String toString() {
        if (nomeUsuario == null || nomeUsuario.trim().isEmpty()) {
            return "andar=" + andar + ", direcao=" + direcao;
        }
        return "usuario=" + nomeUsuario + ", andar=" + andar + ", direcao=" + direcao;
    }
}
