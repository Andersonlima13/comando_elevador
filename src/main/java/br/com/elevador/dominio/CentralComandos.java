package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;

public class CentralComandos implements RequisitarElevador {
    private final RegrasElevador regras;
    private final GaiolaElevador gaiola;
    private final List<RequisicaoElevador> requisicoes;
    private final List<String> historicoInteracoes;

    public CentralComandos(RegrasElevador regras, GaiolaElevador gaiola) {
        this.regras = regras;
        this.gaiola = gaiola;
        this.requisicoes = new ArrayList<>();
        this.historicoInteracoes = new ArrayList<>();
    }

    @Override
    public void requisitarElevador(int andar) {
        registrarEscolhaDireta(andar);
    }

    @Override
    public void chamarElevador(int andar, DirecaoElevador direcao) {
        registrarChamadaExterna(andar, direcao);
    }

    public boolean registrarEscolhaDireta(int andar) {
        return registrarRequisicao(andar, DirecaoElevador.PARADO, "Escolha direta de andar");
    }

    public boolean registrarChamadaExterna(int andar, DirecaoElevador direcao) {
        if (direcao == null || direcao == DirecaoElevador.PARADO) {
            historicoInteracoes.add("Chamada externa inválida para andar " + andar + " (direção ausente).");
            return false;
        }

        return registrarRequisicao(andar, direcao, "Chamada externa");
    }

    private boolean registrarRequisicao(int andar, DirecaoElevador direcao, String origem) {
        int ultimoAndar = gaiola.getQuantidadePavimentos() - 1;
        if (!regras.validarAndar(andar, ultimoAndar)) {
            historicoInteracoes
                    .add(origem + ": andar " + andar + " rejeitado (fora do intervalo 0-" + ultimoAndar + ").");
            return false;
        }

        if (contemAndarNaFila(andar)) {
            historicoInteracoes.add(origem + ": andar " + andar + " já está na fila e não foi duplicado.");
            return false;
        }

        requisicoes.add(new RequisicaoElevador(andar, direcao));
        historicoInteracoes.add(origem + ": andar " + andar + " registrado com direção " + direcao + ".");
        return true;
    }

    private boolean contemAndarNaFila(int andar) {
        for (RequisicaoElevador requisicao : requisicoes) {
            if (requisicao.getAndar() == andar) {
                return true;
            }
        }
        return false;
    }

    public RegrasElevador getRegras() {
        return regras;
    }

    public GaiolaElevador getGaiola() {
        return gaiola;
    }

    public List<RequisicaoElevador> getRequisicoes() {
        return new ArrayList<>(requisicoes);
    }

    public List<String> getHistoricoInteracoes() {
        return new ArrayList<>(historicoInteracoes);
    }
}
