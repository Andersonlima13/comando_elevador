package br.com.elevador.dominio;

import br.com.elevador.estado.ElevadorParado;
import br.com.elevador.estado.EstadoElevador;

// contexto da gaiola , elevador deve ter um estado inicial

public class GaiolaElevador {
    private final int quantidadePavimentos;
    private int andarAtual;
    private boolean portaAberta;
    private EstadoElevador estadoAtual;

    public GaiolaElevador(int quantidadePavimentos) {
        this(quantidadePavimentos, 0, true);
    }

    public GaiolaElevador(int quantidadePavimentos, int andarAtual, boolean portaAberta) {
        this.quantidadePavimentos = quantidadePavimentos;
        this.andarAtual = Math.max(0, Math.min(andarAtual, quantidadePavimentos - 1));
        this.portaAberta = portaAberta;
        this.estadoAtual = new ElevadorParado();
    }

    public void mudarEstado(EstadoElevador novoEstado) {
        this.estadoAtual = novoEstado;

    }

    public void abrirPorta() {
        this.portaAberta = true;
    }

    public void fecharPorta() {
        this.portaAberta = false;
    }

    public void subir() {
        if (estadoAtual != null) {
            estadoAtual.subir(this);
        }
    }

    public void descer() {
        if (estadoAtual != null) {
            estadoAtual.descer(this);
        }
    }

    public int getQuantidadePavimentos() {
        return quantidadePavimentos;
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public void setAndarAtual(int andarAtual) {
        this.andarAtual = Math.max(0, Math.min(andarAtual, quantidadePavimentos - 1));
    }

    public boolean isPortaAberta() {
        return portaAberta;
    }

    public EstadoElevador getEstadoAtual() {
        return estadoAtual;
    }
}
