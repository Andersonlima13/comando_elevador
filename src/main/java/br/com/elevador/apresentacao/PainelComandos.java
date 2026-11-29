package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;
import br.com.elevador.dominio.RequisitarElevador;

public class PainelComandos implements RequisitarElevador {
    private final RequisitarElevador central;

    public PainelComandos(RequisitarElevador central) {
        this.central = central;
    }

    public PainelComandos(CentralComandos central) {
        this((RequisitarElevador) central);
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

    public void solicitarAbrirPorta() {
        abrirPorta();
    }

    public void solicitarFecharPorta() {
        fecharPorta();
    }
}
