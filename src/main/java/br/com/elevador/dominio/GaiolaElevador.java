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
        this.quantidadePavimentos = quantidadePavimentos;
        this.andarAtual = 0;
        this.portaAberta = true;
        this.estadoAtual = new ElevadorParado();
    }

    public void mudarEstado(EstadoElevador novoEstado) {
        this.estadoAtual = novoEstado;

    }

    public void abrirPorta() {
        // TODO: abrir a porta somente fora do deslocamento.
    }

    public void fecharPorta() {
        // TODO: fechar a porta antes de iniciar o deslocamento.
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

    public boolean isPortaAberta() {
        return portaAberta;
    }

    public EstadoElevador getEstadoAtual() {
        return estadoAtual;
    }
}
