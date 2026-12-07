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

    public void solicitarAbrirPorta() {
        // TODO: delegar à central quando a regra permitir.
    }

    public void solicitarFecharPorta() {
        // TODO: delegar à central quando a regra permitir.
    }

    public boolean escolherAndarDiretamente(int andar) {
        return central.registrarEscolhaDireta(andar);
    }

    public boolean chamarParaSubir(int andar) {
        return central.registrarChamadaExterna(andar, DirecaoElevador.SUBINDO);
    }

    public boolean chamarParaDescer(int andar) {
        return central.registrarChamadaExterna(andar, DirecaoElevador.DESCENDO);
    }
}
