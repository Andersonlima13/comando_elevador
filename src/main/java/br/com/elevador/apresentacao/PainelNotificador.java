package br.com.elevador.apresentacao;

import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RequisicaoElevador;
import java.util.ArrayList;
import java.util.List;

public class PainelNotificador {
    private int andarAtual;
    private String estadoAtual;
    private String portaAtual;
    private List<RequisicaoElevador> fila = new ArrayList<>();

    public void atualizar(GaiolaElevador gaiola,
                         List<RequisicaoElevador> requisicoes) {
        andarAtual = gaiola.getAndarAtual();
        estadoAtual = gaiola.getEstadoAtual().getClass().getSimpleName();
        portaAtual = gaiola.getPorta().name();
        fila = requisicoes == null
                ? new ArrayList<>()
                : new ArrayList<>(requisicoes);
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
