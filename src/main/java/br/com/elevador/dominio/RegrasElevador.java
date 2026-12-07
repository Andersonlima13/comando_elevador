package br.com.elevador.dominio;

public final class RegrasElevador {
    private static final RegrasElevador INSTANCE = new RegrasElevador();

    private RegrasElevador() {
    }

    public static RegrasElevador getInstance() {
        return INSTANCE;
    }

    public boolean validarAndar(int andar, int ultimoAndar) {
        return andar >= 0 && andar <= ultimoAndar;
    }

    public boolean podeAtenderNoSentidoAtual(RequisicaoElevador requisicao,
            int andarAtual,
            DirecaoElevador direcaoAtual) {
        if (requisicao == null || direcaoAtual == null) {
            return false;
        }

        if (direcaoAtual == DirecaoElevador.SUBINDO) {
            return requisicao.getAndar() >= andarAtual;
        }
        if (direcaoAtual == DirecaoElevador.DESCENDO) {
            return requisicao.getAndar() <= andarAtual;
        }
        return true;
    }

    public boolean validarPortaDuranteDeslocamento(boolean portaAberta) {
        return !portaAberta;
    }

    // Requisito 5: elevador parado mantém porta aberta.
    public boolean portaDeveFicarAbertaQuandoParado(DirecaoElevador estadoAtual) {
        return estadoAtual == DirecaoElevador.PARADO;
    }

    // Requisito 7: iniciar subida ou descida exige porta fechada.
    public boolean portaDeveFecharAoIniciarDeslocamento(DirecaoElevador estadoAtual) {
        return estadoAtual == DirecaoElevador.SUBINDO
                || estadoAtual == DirecaoElevador.DESCENDO;
    }

    // Requisito 8: ao chegar ao destino, a porta deve abrir automaticamente.
    public boolean portaDeveAbrirAoChegarNoDestino(int andarAtual, int andarDestino) {
        return andarAtual == andarDestino;
    }
}
