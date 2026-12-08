package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;
import br.com.elevador.dominio.RequisicaoElevador;
import java.util.List;

public class PainelComandos {
    private final CentralComandos central;
    private final PainelNotificador painelNotificador;

    public PainelComandos(CentralComandos central, PainelNotificador painelNotificador) {
        if (central == null) {
            throw new IllegalArgumentException("CentralComandos não pode ser nula.");
        }
        if (painelNotificador == null) {
            throw new IllegalArgumentException("PainelNotificador não pode ser nulo.");
        }
        this.central = central;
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

    public int getAndarAtual() {
        return painelNotificador.getAndarAtual();
    }

    public String getEstadoAtual() {
        return painelNotificador.getEstadoAtual();
    }

    public String getDirecaoMovimento() {
        return painelNotificador.getDirecaoMovimento();
    }

    public String getPortaAtual() {
        return painelNotificador.getPortaAtual();
    }

    public List<RequisicaoElevador> getFila() {
        return painelNotificador.getFila();
    }

    public PainelNotificador getPainelNotificador() {
        return painelNotificador;
    }
}
