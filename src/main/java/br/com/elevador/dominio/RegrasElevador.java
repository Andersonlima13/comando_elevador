package br.com.elevador.dominio;

public final class RegrasElevador {
    private static final RegrasElevador INSTANCE = new RegrasElevador();

    private RegrasElevador() {
    }

    public static RegrasElevador getInstance() {
        return INSTANCE;
    }

    public boolean validarAndar(int andar, int ultimoAndar) {
        // TODO: validar se o andar está dentro dos limites da gaiola.
        return false;
    }

    public boolean podeAtenderNoSentidoAtual(RequisicaoElevador requisicao,
            int andarAtual,
            DirecaoElevador direcaoAtual) {
        // TODO: aplicar prioridade por sentido da gaiola.
        return false;
    }

    public boolean validarPortaDuranteDeslocamento(boolean portaAberta) {
        // TODO: impedir deslocamento enquanto a porta estiver aberta.
        return false;
    }
}
