package br.com.elevador.observador;

import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.PortaElevador;

public class ObservadorPainel implements ObservadorElevador {
    private Integer ultimoAndar;
    private Object ultimoEstado;
    private PortaElevador ultimaPorta;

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
