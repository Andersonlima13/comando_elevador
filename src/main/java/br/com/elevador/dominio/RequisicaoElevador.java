package br.com.elevador.dominio;

public class RequisicaoElevador implements RequisitarElevador {
    private final int andar;
    private final DirecaoElevador direcao;
    private final String nomeUsuario;
    private final GaiolaElevador gaiola;

    public RequisicaoElevador(GaiolaElevador gaiola) {
        this(0, DirecaoElevador.PARADO, null, gaiola);
    }

    public RequisicaoElevador(int andar, DirecaoElevador direcao) {
        this(andar, direcao, null, null);
    }

    public RequisicaoElevador(int andar, DirecaoElevador direcao, String nomeUsuario) {
        this(andar, direcao, nomeUsuario, null);
    }

    private RequisicaoElevador(int andar, DirecaoElevador direcao, String nomeUsuario, GaiolaElevador gaiola) {
        this.andar = andar;
        this.direcao = direcao;
        this.nomeUsuario = nomeUsuario;
        this.gaiola = gaiola;
    }


    /// essa implementacao precisa ser refatorada

    @Override
    public void requisitarElevador(int andarSolicitado) {
        if (gaiola == null) {
            throw new IllegalStateException("Serviço real não possui uma gaiola associada.");
        }

        RegrasElevador regras = RegrasElevador.getInstance();
        regras.validarAndar(andarSolicitado, gaiola.getQuantidadePavimentos() - 1);

        if (andarSolicitado == gaiola.getAndarAtual()) {
            gaiola.mudarEstado(gaiola.getEstadoParado());
            gaiola.setPorta(PortaElevador.ABERTA);
            return;
        }

        gaiola.setPorta(PortaElevador.FECHADA);

        if (andarSolicitado > gaiola.getAndarAtual()) {
            gaiola.mudarEstado(gaiola.getEstadoSubindo());
            while (gaiola.getAndarAtual() < andarSolicitado) {
                gaiola.setAndarAtual(gaiola.getAndarAtual() + 1);
            }
        } else {
            gaiola.mudarEstado(gaiola.getEstadoDescendo());
            while (gaiola.getAndarAtual() > andarSolicitado) {
                gaiola.setAndarAtual(gaiola.getAndarAtual() - 1);
            }
        }

        gaiola.mudarEstado(gaiola.getEstadoParado());
        gaiola.setPorta(PortaElevador.ABERTA);
    }
    

    @Override
    public void chamarElevador(int andarSolicitado, DirecaoElevador direcaoSolicitada) {
        if (gaiola == null) {
            throw new IllegalStateException("Serviço real não possui uma gaiola associada.");
        }

        RegrasElevador regras = RegrasElevador.getInstance();
        regras.validarAndar(andarSolicitado, gaiola.getQuantidadePavimentos() - 1);

        boolean direcaoCoerente = direcaoSolicitada == DirecaoElevador.SUBINDO
                && andarSolicitado >= gaiola.getAndarAtual()
                || direcaoSolicitada == DirecaoElevador.DESCENDO
                && andarSolicitado <= gaiola.getAndarAtual();

        if (!direcaoCoerente) {
            gaiola.mudarEstado(gaiola.getEstadoParado());
            gaiola.setPorta(PortaElevador.ABERTA);
            return;
        }

        requisitarElevador(andarSolicitado);
    }

    @Override
    public void abrirPorta() {
        if (gaiola == null) {
            throw new IllegalStateException("Serviço real não possui uma gaiola associada.");
        }
        gaiola.setPorta(PortaElevador.ABERTA);
    }

    @Override
    public void fecharPorta() {
        if (gaiola == null) {
            throw new IllegalStateException("Serviço real não possui uma gaiola associada.");
        }
        gaiola.setPorta(PortaElevador.FECHADA);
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
