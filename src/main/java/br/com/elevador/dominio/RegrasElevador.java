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

        int andarSolicitado = requisicao.getAndar();
        if (direcaoAtual == DirecaoElevador.SUBINDO) {
            return andarSolicitado >= andarAtual;
        }

        if (direcaoAtual == DirecaoElevador.DESCENDO) {
            return andarSolicitado <= andarAtual;
        }

        return true;
    }

    public boolean validarPortaDuranteDeslocamento(boolean portaAberta) {
        return !portaAberta;
    }

    // Requisito 5: elevador parado deve manter porta aberta.
    public boolean portaDeveFicarAbertaQuandoParado(DirecaoElevador estadoAtual) {
        return estadoAtual == DirecaoElevador.PARADO;
    }

    // Requisito 7: ao iniciar subida/descida, porta deve fechar.
    public boolean portaDeveFecharAoIniciarDeslocamento(DirecaoElevador estadoAtual) {
        return estadoAtual == DirecaoElevador.SUBINDO || estadoAtual == DirecaoElevador.DESCENDO;
    }

    // Requisito 8: ciclo automatico da porta no deslocamento e chegada ao destino.
    public boolean portaDeveAbrirAoChegarNoDestino(int andarAtual, int andarDestino) {
        return andarAtual == andarDestino;
    }
}
