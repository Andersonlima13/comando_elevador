package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;

public class CentralComandos implements RequisitarElevador {
    private final RegrasElevador regras;
    private final GaiolaElevador gaiola;
    private final RequisitarElevador servicoReal;
    private final List<RequisicaoElevador> requisicoes;
    private final List<String> historicoInteracoes;

    public CentralComandos(RegrasElevador regras, RequisitarElevador servicoReal) {
        this.regras = regras;
        this.servicoReal = servicoReal;
        this.gaiola = servicoReal instanceof GaiolaElevador
                ? (GaiolaElevador) servicoReal
                : null;
        this.requisicoes = new ArrayList<>();
        this.historicoInteracoes = new ArrayList<>();
    }

    @Override
    public void requisitarElevador(int andar) {
        registrarEscolhaDireta(andar);

        if (gaiola == null || !regras.validarAndar(andar, gaiola.getQuantidadePavimentos() - 1)) {
            return;
        }

        servicoReal.requisitarElevador(andar);
        requisicoes.removeIf(item -> item.getAndar() == andar);
    }

    @Override
    public void chamarElevador(int andar, DirecaoElevador direcao) {
        registrarChamadaExterna(andar, direcao);

        if (gaiola == null || !regras.validarAndar(andar, gaiola.getQuantidadePavimentos() - 1)) {
            return;
        }

        servicoReal.chamarElevador(andar, direcao);
        requisicoes.removeIf(item -> item.getAndar() == andar);
    }

    public boolean registrarEscolhaDireta(int andar) {
        return registrarRequisicao(andar, DirecaoElevador.PARADO, "Escolha direta de andar");
    }

    public boolean registrarChamadaExterna(int andar, DirecaoElevador direcao) {
        if (direcao == null || direcao == DirecaoElevador.PARADO) {
            historicoInteracoes.add("Chamada externa inválida para andar " + andar
                    + " (direção ausente).");
            return false;
        }

        return registrarRequisicao(andar, direcao, "Chamada externa");
    }

    private boolean registrarRequisicao(int andar, DirecaoElevador direcao, String origem) {
        if (gaiola == null) {
            historicoInteracoes.add(origem + ": serviço real indisponível.");
            return false;
        }

        int ultimoAndar = gaiola.getQuantidadePavimentos() - 1;
        if (!regras.validarAndar(andar, ultimoAndar)) {
            historicoInteracoes.add(origem + ": andar " + andar
                    + " rejeitado (fora do intervalo 0-" + ultimoAndar + ").");
            return false;
        }

        if (contemAndarNaFila(andar)) {
            historicoInteracoes.add(origem + ": andar " + andar
                    + " já está na fila e não foi duplicado.");
            return false;
        }

        requisicoes.add(new RequisicaoElevador(andar, direcao));
        historicoInteracoes.add(origem + ": andar " + andar
                + " registrado com direção " + direcao + ".");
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

    @Override
    public void abrirPorta() {
        servicoReal.abrirPorta();
    }

    @Override
    public void fecharPorta() {
        servicoReal.fecharPorta();
    }

    public RegrasElevador getRegras() {
        return regras;
    }

    public GaiolaElevador getGaiola() {
        return gaiola;
    }

    public RequisitarElevador getServicoReal() {
        return servicoReal;
    }

    public List<RequisicaoElevador> getRequisicoes() {
        return new ArrayList<>(requisicoes);
    }

    public List<String> getHistoricoInteracoes() {
        return new ArrayList<>(historicoInteracoes);
    }
}
