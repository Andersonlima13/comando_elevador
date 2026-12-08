package br.com.elevador.dominio;

import java.util.List;

public class MecanismoSubidaPrimeiro implements MecanismoElevador {

    @Override
    public DirecaoElevador definirSentidoInicial(int andarAtual, int andarDestino) {
        if (andarDestino > andarAtual) {
            return DirecaoElevador.SUBINDO;
        }
        if (andarDestino < andarAtual) {
            return DirecaoElevador.DESCENDO;
        }
        return DirecaoElevador.PARADO;
    }

    @Override
    public RequisicaoElevador selecionarProximaRequisicao(
            List<RequisicaoElevador> requisicoes,
            int andarAtual,
            DirecaoElevador sentidoAtual) {

        if (requisicoes == null || requisicoes.isEmpty()) {
            return null;
        }

        if (sentidoAtual == DirecaoElevador.SUBINDO) {
            RequisicaoElevador maiorAbaixo = null;
            for (RequisicaoElevador requisicao : requisicoes) {
                if (requisicao != null && requisicao.getAndar() < andarAtual
                        && (maiorAbaixo == null
                        || requisicao.getAndar() > maiorAbaixo.getAndar())) {
                    maiorAbaixo = requisicao;
                }
            }
            return maiorAbaixo;
        }

        if (sentidoAtual == DirecaoElevador.DESCENDO) {
            RequisicaoElevador menorAcima = null;
            for (RequisicaoElevador requisicao : requisicoes) {
                if (requisicao != null && requisicao.getAndar() > andarAtual
                        && (menorAcima == null
                        || requisicao.getAndar() < menorAcima.getAndar())) {
                    menorAcima = requisicao;
                }
            }
            return menorAcima;
        }

        RequisicaoElevador proxima = null;
        for (RequisicaoElevador requisicao : requisicoes) {
            if (requisicao == null) {
                continue;
            }
            if (proxima == null
                    || Math.abs(requisicao.getAndar() - andarAtual)
                    < Math.abs(proxima.getAndar() - andarAtual)) {
                proxima = requisicao;
            }
        }
        return proxima;
    }

    @Override
    public boolean deveInverterSentido(List<RequisicaoElevador> requisicoes,
                                       int andarAtual,
                                       DirecaoElevador sentidoAtual) {
        if (requisicoes == null || requisicoes.isEmpty()) {
            return false;
        }

        if (sentidoAtual == DirecaoElevador.SUBINDO) {
            for (RequisicaoElevador requisicao : requisicoes) {
                if (requisicao != null && requisicao.getAndar() >= andarAtual) {
                    return false;
                }
            }
        }

        if (sentidoAtual == DirecaoElevador.DESCENDO) {
            for (RequisicaoElevador requisicao : requisicoes) {
                if (requisicao != null && requisicao.getAndar() <= andarAtual) {
                    return false;
                }
            }
        }

        return true;
    }
}
