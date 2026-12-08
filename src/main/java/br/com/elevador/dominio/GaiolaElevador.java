package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;

import br.com.elevador.estado.ElevadorDescendo;
import br.com.elevador.estado.ElevadorParado;
import br.com.elevador.estado.ElevadorSubindo;
import br.com.elevador.estado.EstadoElevador;
import br.com.elevador.observador.ObservadorElevador;

public class GaiolaElevador implements RequisitarElevador {
    private final int quantidadePavimentos;
    private int andarAtual;
    private PortaElevador porta;
    private EstadoElevador estadoAtual;

    private final ElevadorParado estadoParado;
    private final ElevadorSubindo estadoSubindo;
    private final ElevadorDescendo estadoDescendo;
    private final List<ObservadorElevador> observadores;

    public GaiolaElevador(int quantidadePavimentos) {
        this(quantidadePavimentos, 0, true);
    }

    public GaiolaElevador(int quantidadePavimentos, int andarInicial, boolean portaInicialAberta) {
        if (quantidadePavimentos < 1) {
            throw new IllegalArgumentException("A quantidade de pavimentos deve ser maior que zero.");
        }
        if (andarInicial < 0 || andarInicial >= quantidadePavimentos) {
            throw new IllegalArgumentException("Andar inicial fora dos limites da gaiola.");
        }

        this.quantidadePavimentos = quantidadePavimentos;
        this.andarAtual = andarInicial;
        this.porta = portaInicialAberta ? PortaElevador.ABERTA : PortaElevador.FECHADA;
        this.estadoParado = new ElevadorParado();
        this.estadoSubindo = new ElevadorSubindo();
        this.estadoDescendo = new ElevadorDescendo();
        this.estadoAtual = estadoParado;
        this.observadores = new ArrayList<>();
    }

    public void mudarEstado(EstadoElevador novoEstado) {
        if (novoEstado == null) {
            throw new IllegalArgumentException("O novo estado não pode ser nulo.");
        }
        this.estadoAtual = novoEstado;
        notificarObservadores();
    }

    @Override
    public void abrirPorta() {
        if (estadoAtual == estadoSubindo || estadoAtual == estadoDescendo) {
            return;
        }
        porta = PortaElevador.ABERTA;
        notificarObservadores();
    }

    @Override
    public void fecharPorta() {
        porta = PortaElevador.FECHADA;
        notificarObservadores();
    }

    @Override
    public void requisitarElevador(int andar) {
        if (!RegrasElevador.getInstance().validarAndar(andar, quantidadePavimentos - 1)) {
            return;
        }

        if (andar == andarAtual) {
            mudarEstado(estadoParado);
            abrirPorta();
            return;
        }

        fecharPorta();

        if (andar > andarAtual) {
            mudarEstado(estadoSubindo);
            while (andarAtual < andar) {
                andarAtual++;
                notificarObservadores();
            }
        } else {
            mudarEstado(estadoDescendo);
            while (andarAtual > andar) {
                andarAtual--;
                notificarObservadores();
            }
        }

        mudarEstado(estadoParado);
        abrirPorta();
    }

    @Override
    public void chamarElevador(int andar, DirecaoElevador direcao) {
        if (!RegrasElevador.getInstance().validarAndar(andar, quantidadePavimentos - 1)) {
            return;
        }

        if (direcao == DirecaoElevador.SUBINDO && andar >= andarAtual) {
            mudarEstado(estadoSubindo);
        } else if (direcao == DirecaoElevador.DESCENDO && andar <= andarAtual) {
            mudarEstado(estadoDescendo);
        } else {
            mudarEstado(estadoParado);
            abrirPorta();
            return;
        }

        requisitarElevador(andar);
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

    public void setAndarAtual(int andar) {
        if (!RegrasElevador.getInstance().validarAndar(andar, quantidadePavimentos - 1)) {
            return;
        }
        andarAtual = andar;
        notificarObservadores();
    }

    public void adicionarObservador(ObservadorElevador observador) {
        if (observador != null) {
            observadores.add(observador);
        }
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

    public PortaElevador getPorta() {
        return porta;
    }

    public boolean isPortaAberta() {
        return porta == PortaElevador.ABERTA;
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