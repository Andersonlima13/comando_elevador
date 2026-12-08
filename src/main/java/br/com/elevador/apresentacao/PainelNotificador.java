package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RequisicaoElevador;
import br.com.elevador.observador.ObservadorElevador;
import java.util.ArrayList;
import java.util.List;

public class PainelNotificador implements ObservadorElevador {
    private final CentralComandos central;
    private int andarAtual;
    private String estadoAtual;
    private String portaAtual;
    private List<RequisicaoElevador> fila;

    public PainelNotificador() {
        this(null);
    }

    public PainelNotificador(CentralComandos central) {
        this.central = central;
        this.fila = new ArrayList<>();
    }

    @Override
    public void atualizarPainel(GaiolaElevador gaiola) {
        if (gaiola == null) {
            return;
        }

        andarAtual = gaiola.getAndarAtual();
        estadoAtual = gaiola.getEstadoAtual().getClass().getSimpleName();
        portaAtual = gaiola.getPorta().name();
        fila = central == null
                ? new ArrayList<>()
                : central.getRequisicoes();
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public String getEstadoAtual() {
        return estadoAtual;
    }

    public String getPortaAtual() {
        return portaAtual;
    }

    public List<RequisicaoElevador> getFila() {
        return new ArrayList<>(fila);
    }

    @Override
    public String toString() {
        return "andar=" + andarAtual
                + ", estado=" + estadoAtual
                + ", porta=" + portaAtual
                + ", fila=" + fila;
    }
}
