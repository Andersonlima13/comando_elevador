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
        if (requisicao == null) {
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
}
