package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;

public class PainelComandos {
    private final CentralComandos central;

    public PainelComandos(CentralComandos central) {
        this.central = central;
    }

    public void escolherAndarDiretamente(int andar) {
        central.requisitarElevador(andar);
    }

    public void chamarElevador(int andar, DirecaoElevador direcao) {
        central.chamarElevador(andar, direcao);
    }

    public void abrirPorta() {
        central.abrirPorta();
    }

    public void fecharPorta() {
        central.fecharPorta();
    }
}
