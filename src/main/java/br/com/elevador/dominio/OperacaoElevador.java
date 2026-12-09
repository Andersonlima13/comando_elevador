package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;

public class OperacaoElevador {
    private final RegrasElevador regras;

    public OperacaoElevador(RegrasElevador regras) {
        if (regras == null) {
            throw new IllegalArgumentException("RegrasElevador não pode ser nula.");
        }
        this.regras = regras;
    }

    public List<RequisicaoElevador> calcularOrdemPrioritaria(
            List<RequisicaoElevador> requisicoes,
            int andarAtual,
            DirecaoElevador sentidoAtual) {

        if (requisicoes == null || requisicoes.isEmpty()) {
            return new ArrayList<>();
        }

        List<RequisicaoElevador> pendentes = new ArrayList<>(requisicoes);
        List<RequisicaoElevador> ordem = new ArrayList<>();
        int andarReferencia = andarAtual;
        DirecaoElevador sentido = sentidoAtual;

        if (sentido == null || sentido == DirecaoElevador.PARADO) {
            RequisicaoElevador primeira = pendentes.get(0);
            sentido = regras.definirSentidoInicial(andarReferencia,
                    primeira.getAndarDesejado());
        }

        while (!pendentes.isEmpty()) {
            RequisicaoElevador proxima = regras.selecionarProximaRequisicao(
                    pendentes, andarReferencia, sentido);

            if (proxima == null) {
                switch (sentido) {
                    case SUBINDO -> sentido = DirecaoElevador.DESCENDO;
                    case DESCENDO -> sentido = DirecaoElevador.SUBINDO;
                    default -> proxima = pendentes.get(0);
                }
                if (proxima == null) {
                    continue;
                }
            }

            ordem.add(proxima);
            pendentes.remove(proxima);
            andarReferencia = proxima.getAndarDesejado();

            if (regras.deveInverterSentido(pendentes, andarReferencia, sentido)) {
                sentido = sentido == DirecaoElevador.SUBINDO
                        ? DirecaoElevador.DESCENDO
                        : DirecaoElevador.SUBINDO;
            }
        }

        return ordem;
    }
}
