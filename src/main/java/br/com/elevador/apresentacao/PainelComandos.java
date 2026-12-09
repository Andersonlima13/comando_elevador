package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RequisicaoElevador;
import java.util.ArrayList;
import java.util.List;

public class PainelComandos {
    private final CentralComandos central;
    private final PainelNotificador painelNotificador;
    private final List<RequisicaoElevador> requisicoes;

    public PainelComandos(CentralComandos central, PainelNotificador painelNotificador) {
        this(central, painelNotificador, null);
    }

    public PainelComandos(CentralComandos central, PainelNotificador painelNotificador, Integer andarAtual) {
        if (central == null) {
            throw new IllegalArgumentException("CentralComandos não pode ser nula.");
        }
        if (painelNotificador == null) {
            throw new IllegalArgumentException("PainelNotificador não pode ser nulo.");
        }
        this.central = central;
        this.painelNotificador = painelNotificador;
        this.requisicoes = new ArrayList<>();
        if (andarAtual != null) {
            painelNotificador.atualizarAndarAtual(andarAtual);
        }
    }

    public void escolherAndarDiretamente(Usuario usuario, int andar) {
        escolherAndarDiretamente(usuario,
                usuario == null ? painelNotificador.getAndarAtual() : usuario.getAndarAtual(),
                andar);
    }

    public void escolherAndarDiretamente(Usuario usuario,
                                         int andarAtual,
                                         int andarDesejado) {
        GaiolaElevador cabine = central.garantirGaiolaInstanciada();
        RequisicaoElevador requisicao = new RequisicaoElevador(
                cabine,
                usuario == null ? null : usuario.getNome(),
                andarAtual,
                andarDesejado,
                DirecaoElevador.PARADO);

        if (central.registrarRequisicaoElevador(requisicao)) {
            requisicoes.add(requisicao);
        }
    }

    public void chamarElevador(Usuario usuario, int andar, DirecaoElevador direcao) {
        chamarElevador(usuario,
                usuario == null ? painelNotificador.getAndarAtual() : usuario.getAndarAtual(),
                andar,
                direcao);
    }

    public void chamarElevador(Usuario usuario,
                               int andarAtual,
                               int andarDesejado,
                               DirecaoElevador direcao) {
        GaiolaElevador cabine = central.garantirGaiolaInstanciada();
        RequisicaoElevador requisicao = new RequisicaoElevador(
                cabine,
                usuario == null ? null : usuario.getNome(),
                andarAtual,
                andarDesejado,
                direcao);

        if (central.registrarRequisicaoElevador(requisicao)) {
            requisicoes.add(requisicao);
        }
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
        return new ArrayList<>(requisicoes);
    }

    public PainelNotificador getPainelNotificador() {
        return painelNotificador;
    }
}
