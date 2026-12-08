package br.com.elevador.dominio;

public final class RegrasElevador {
    public static final int NUMERO_PAVIMENTOS_PADRAO = 15;
    public static final int ULTIMO_ANDAR = NUMERO_PAVIMENTOS_PADRAO;

    private static final RegrasElevador INSTANCE = new RegrasElevador();

    private RegrasElevador() {
    }

    public static RegrasElevador getInstance() {
        return INSTANCE;
    }

    public boolean validarAndar(int andar, int ultimoAndar) {
        if (andar < 0 || andar > ULTIMO_ANDAR) {
            throw new IllegalArgumentException(
                    "Andar inválido: " + andar + " no projeto existem andares de 0 até " + ULTIMO_ANDAR + ".");
        }

        if (ultimoAndar >= 0 && andar > ultimoAndar) {
            throw new IllegalArgumentException(
                    "Andar inválido: " + andar + " excede o último andar desta gaiola: " + ultimoAndar + ".");
        }

        return true;
    }

    public void validarQuantidadePavimentos(int quantidadePavimentos) {
        if (quantidadePavimentos != NUMERO_PAVIMENTOS_PADRAO) {
            throw new IllegalArgumentException(
                    "Quantidade de pavimentos inválida: toda gaiola deve possuir "
                            + NUMERO_PAVIMENTOS_PADRAO + " pavimentos.");
        }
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
