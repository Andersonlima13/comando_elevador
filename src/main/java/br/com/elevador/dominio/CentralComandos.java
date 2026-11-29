package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;

public class CentralComandos implements RequisitarElevador {
    private final RegrasElevador regras;
    private final GaiolaElevador gaiola;
    private final RequisitarElevador servicoReal;
    private final List<RequisicaoElevador> requisicoes;

    public CentralComandos(RegrasElevador regras, GaiolaElevador gaiola) {
        this.regras = regras;
        this.gaiola = gaiola;
        this.servicoReal = gaiola;
        this.requisicoes = new ArrayList<>();
    }

    public CentralComandos(RegrasElevador regras, RequisitarElevador servicoReal) {
        this.regras = regras;
        this.servicoReal = servicoReal;
        this.gaiola = servicoReal instanceof GaiolaElevador
                ? (GaiolaElevador) servicoReal
                : null;
        this.requisicoes = new ArrayList<>();
    }

    @Override
    public void requisitarElevador(int andar) {
        if (!regras.validarAndar(andar, gaiola != null
                ? gaiola.getQuantidadePavimentos() - 1
                : Integer.MAX_VALUE)) {
            return;
        }

        adicionarRequisicao(new RequisicaoElevador(andar, DirecaoElevador.PARADO));
        servicoReal.requisitarElevador(andar);
        requisicoes.removeIf(item -> item.getAndar() == andar && item.getDirecao() == DirecaoElevador.PARADO);
    }

    @Override
    public void chamarElevador(int andar, DirecaoElevador direcao) {
        if (!regras.validarAndar(andar, gaiola != null
                ? gaiola.getQuantidadePavimentos() - 1
                : Integer.MAX_VALUE)) {
            return;
        }

        adicionarRequisicao(new RequisicaoElevador(andar, direcao));
        servicoReal.chamarElevador(andar, direcao);
    }

    @Override
    public void abrirPorta() {
        if (gaiola != null && regras.validarPortaDuranteDeslocamento(gaiola.isPortaAberta())) {
            servicoReal.abrirPorta();
            return;
        }
        servicoReal.abrirPorta();
    }

    @Override
    public void fecharPorta() {
        servicoReal.fecharPorta();
    }

    private void adicionarRequisicao(RequisicaoElevador requisicao) {
        boolean jaRegistrada = requisicoes.stream()
                .anyMatch(item -> item.getAndar() == requisicao.getAndar()
                        && item.getDirecao() == requisicao.getDirecao());
        if (!jaRegistrada) {
            requisicoes.add(requisicao);
        }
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
}
