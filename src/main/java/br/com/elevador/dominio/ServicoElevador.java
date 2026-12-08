package br.com.elevador.dominio;

public class ServicoElevador implements RequisitarElevador {
    private final GaiolaElevador gaiola;

    public ServicoElevador(GaiolaElevador gaiola) {
        if (gaiola == null) {
            throw new IllegalArgumentException("GaiolaElevador não pode ser nula.");
        }
        this.gaiola = gaiola;
    }

    @Override
    public void requisitarElevador(int andarSolicitado) {
        RegrasElevador.getInstance().validarAndar(
                andarSolicitado, gaiola.getQuantidadePavimentos() - 1);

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
        RegrasElevador.getInstance().validarAndar(
                andarSolicitado, gaiola.getQuantidadePavimentos() - 1);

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
        gaiola.setPorta(PortaElevador.ABERTA);
    }

    @Override
    public void fecharPorta() {
        gaiola.setPorta(PortaElevador.FECHADA);
    }
}
