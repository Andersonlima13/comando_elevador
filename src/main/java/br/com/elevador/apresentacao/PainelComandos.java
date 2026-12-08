package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.observador.ObservadorElevador;
import br.com.elevador.observador.ObservadorPainel;

public class PainelComandos implements ObservadorElevador {
    private final CentralComandos central;
    private final ObservadorPainel observadorPainel;
    private final PainelNotificador painelNotificador;

    public PainelComandos(CentralComandos central,
                          ObservadorPainel observadorPainel,
                          PainelNotificador painelNotificador) {
        this.central = central;
        this.observadorPainel = observadorPainel;
        this.painelNotificador = painelNotificador;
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

    @Override
    public void atualizarPainel(GaiolaElevador gaiola) {
        observadorPainel.atualizarPainel(gaiola);
        painelNotificador.atualizar(gaiola, central.getRequisicoes());
    }

    public PainelNotificador getPainelNotificador() {
        return painelNotificador;
    }
}
