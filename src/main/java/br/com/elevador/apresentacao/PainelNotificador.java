package br.com.elevador.apresentacao;

import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RequisicaoElevador;
import br.com.elevador.estado.ElevadorDescendo;
import br.com.elevador.estado.ElevadorSubindo;
import br.com.elevador.observador.ObservadorElevador;
import java.util.ArrayList;
import java.util.List;

public class PainelNotificador implements ObservadorElevador {
    private final CentralComandos central;
    private int andarAtual;
    private String estadoAtual;
    private String portaAtual;
    private String direcaoMovimento;
    private List<RequisicaoElevador> fila;
    private boolean imprimirAlteracoes;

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
        if (gaiola.getEstadoAtual() instanceof ElevadorSubindo) {
            direcaoMovimento = "SUBINDO";
        } else if (gaiola.getEstadoAtual() instanceof ElevadorDescendo) {
            direcaoMovimento = "DESCENDO";
        } else {
            direcaoMovimento = "PARADO";
        }
        fila = central == null
                ? new ArrayList<>()
                : central.getRequisicoes();

        if (imprimirAlteracoes) {
            System.out.println("Atualização: andar=" + andarAtual
                    + ", estado=" + estadoAtual
                    + ", porta=" + portaAtual
                    + ", direcao=" + direcaoMovimento);
        }
    }

    public void atualizarAndarAtual(Integer andarAtual) {
        if (andarAtual != null) {
            this.andarAtual = andarAtual;
        }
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

    public String getDirecaoMovimento() {
        return direcaoMovimento;
    }

    public List<RequisicaoElevador> getFila() {
        return new ArrayList<>(fila);
    }

    public void configurarImpressaoAlteracoes(boolean habilitar) {
        this.imprimirAlteracoes = habilitar;
    }

    @Override
    public String toString() {
        return "andar=" + andarAtual
                + ", estado=" + estadoAtual
                + ", porta=" + portaAtual
                + ", direcao=" + direcaoMovimento
                + ", fila=" + fila;
    }
}
