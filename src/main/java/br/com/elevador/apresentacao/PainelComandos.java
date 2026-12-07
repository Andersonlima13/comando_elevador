package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;
import br.com.elevador.dominio.RequisitarElevador;

public class PainelComandos implements RequisitarElevador {
    private final CentralComandos central;

    public PainelComandos(CentralComandos central) {
        this.central = central;
    }

    @Override
    public void requisitarElevador(int andar) {
        central.requisitarElevador(andar);
    }

    @Override
    public void chamarElevador(int andar, DirecaoElevador direcao) {
        central.chamarElevador(andar, direcao);
    }

    @Override
    public void abrirPorta() {
        central.abrirPorta();
    }

    @Override
    public void fecharPorta() {
        central.fecharPorta();
    }

    public boolean escolherAndarDiretamente(int andar) {
        central.requisitarElevador(andar);
        return central.getRequisicoes().stream()
                .noneMatch(requisicao -> requisicao.getAndar() == andar);
    }

    public boolean chamarParaSubir(int andar) {
        central.chamarElevador(andar, DirecaoElevador.SUBINDO);
        return central.getRequisicoes().stream()
                .noneMatch(requisicao -> requisicao.getAndar() == andar);
    }

    public boolean chamarParaDescer(int andar) {
        central.chamarElevador(andar, DirecaoElevador.DESCENDO);
        return central.getRequisicoes().stream()
                .noneMatch(requisicao -> requisicao.getAndar() == andar);
    }

    public void solicitarAbrirPorta() {
        central.abrirPorta();
    }

    public void solicitarFecharPorta() {
        central.fecharPorta();
    }
}
