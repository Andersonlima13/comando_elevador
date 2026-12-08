package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;

public class PainelComandos {
    private final CentralComandos central;

    public PainelComandos(CentralComandos central) {
        this.central = central;
    }

    public void escolherAndarDiretamente(Usuario usuario, int andar) {
        central.requisitarElevador(usuario.getNome(), andar);
    }

    public void chamarElevador(Usuario usuario, int andar, DirecaoElevador direcao) {
        central.chamarElevador(usuario.getNome(), andar, direcao);
    }

    public void abrirPorta() {
        central.abrirPorta();
    }

    public void fecharPorta() {
        central.fecharPorta();
    }
}
