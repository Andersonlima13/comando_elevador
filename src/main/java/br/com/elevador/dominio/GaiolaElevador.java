package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;

import br.com.elevador.estado.EstadoElevador;
import br.com.elevador.estado.ElevadorDescendo;
import br.com.elevador.estado.ElevadorParado;
import br.com.elevador.estado.ElevadorSubindo;
import br.com.elevador.observador.ObservadorElevador;

// contexto da gaiola , elevador deve ter um estado inicial

public class GaiolaElevador {
    private final int quantidadePavimentos;
    private int andarAtual;
    private boolean portaAberta;
    private EstadoElevador estadoAtual;
    private final ElevadorParado estadoParado;
    private final ElevadorSubindo estadoSubindo;
    private final ElevadorDescendo estadoDescendo;
    private final List<ObservadorElevador> observadores;

    public GaiolaElevador(int quantidadePavimentos) {
        this.quantidadePavimentos = quantidadePavimentos;
        this.andarAtual = 0;
        this.portaAberta = true;
        this.estadoParado = new ElevadorParado();
        this.estadoSubindo = new ElevadorSubindo();
        this.estadoDescendo = new ElevadorDescendo();
        this.estadoAtual = estadoParado;
        this.observadores = new ArrayList<>();
    }

    public void mudarEstado(EstadoElevador novoEstado) {
        this.estadoAtual = novoEstado;
        notificarObservadores();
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

    public void adicionarObservador(ObservadorElevador observador) {
        observadores.add(observador);
    }

    public void removerObservador(ObservadorElevador observador) {
        observadores.remove(observador);
    }

    private void notificarObservadores() {
        for (ObservadorElevador observador : observadores) {
            observador.atualizarPainel(this);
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

    public ElevadorParado getEstadoParado() {
        return estadoParado;
    }

    public ElevadorSubindo getEstadoSubindo() {
        return estadoSubindo;
    }

    public ElevadorDescendo getEstadoDescendo() {
        return estadoDescendo;
    }
}
