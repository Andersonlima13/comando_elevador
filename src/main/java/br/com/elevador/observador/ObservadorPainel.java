package br.com.elevador.observador;

import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.PortaElevador;
import java.util.ArrayList;
import java.util.List;

public class ObservadorPainel implements ObservadorElevador {
    private final List<ObservadorElevador> subscribers;
    private Integer ultimoAndar;
    private Object ultimoEstado;
    private PortaElevador ultimaPorta;

    public ObservadorPainel() {
        subscribers = new ArrayList<>();
    }

    public void adicionarSubscriber(ObservadorElevador subscriber) {
        if (subscriber != null && !subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
        }
    }

    public void removerSubscriber(ObservadorElevador subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void atualizarPainel(GaiolaElevador gaiola) {
        Integer andarAtual = gaiola.getAndarAtual();
        Object estadoAtual = gaiola.getEstadoAtual();
        PortaElevador portaAtual = gaiola.getPorta();

        boolean mudouAndar = ultimoAndar == null || !ultimoAndar.equals(andarAtual);
        boolean mudouEstado = ultimoEstado == null || ultimoEstado != estadoAtual;
        boolean mudouPorta = ultimaPorta == null || ultimaPorta != portaAtual;

        if (!mudouAndar && !mudouEstado && !mudouPorta) {
            return;
        }

        ultimoAndar = andarAtual;
        ultimoEstado = estadoAtual;
        ultimaPorta = portaAtual;

        for (ObservadorElevador subscriber : new ArrayList<>(subscribers)) {
            subscriber.atualizarPainel(gaiola);
        }
    }

    public Integer getUltimoAndar() {
        return ultimoAndar;
    }

    public Object getUltimoEstado() {
        return ultimoEstado;
    }

    public PortaElevador getUltimaPorta() {
        return ultimaPorta;
    }
}
