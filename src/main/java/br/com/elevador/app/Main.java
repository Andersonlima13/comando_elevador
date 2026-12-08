package br.com.elevador.app;

import br.com.elevador.apresentacao.PainelComandos;
import br.com.elevador.apresentacao.PainelNotificador;
import br.com.elevador.apresentacao.Usuario;
import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RegrasElevador;
import br.com.elevador.dominio.DirecaoElevador;

public class Main {
    public static void main(String[] args) {
        RegrasElevador regras = RegrasElevador.getInstance();

        GaiolaElevador gaiola = new GaiolaElevador(10, 0, true);
        PainelNotificador painelNotificador = new PainelNotificador();
        gaiola.adicionarObservador(painelNotificador);

        CentralComandos central = new CentralComandos(regras, gaiola);
        PainelComandos painelComandos = new PainelComandos(central);
        Usuario usuario = new Usuario(1, "Usuário 1");

        painelComandos.chamarElevador(0, DirecaoElevador.SUBINDO);
        painelComandos.escolherAndarDiretamente(5);
        painelComandos.escolherAndarDiretamente(7);
        painelComandos.chamarElevador(8, DirecaoElevador.DESCENDO);

        System.out.println("Usuário ID: " + usuario.getId());
        System.out.println("Usuário: " + usuario.getNome());
        System.out.println("Andar atual: " + gaiola.getAndarAtual());
        System.out.println("Estado da porta: " + gaiola.getPorta());

        System.out.println("--- Histórico de interações no proxy/central ---");
        for (String evento : central.getHistoricoInteracoes()) {
            System.out.println(evento);
        }

        System.out.println("--- Fila restante ---");
        System.out.println(central.getRequisicoes());
    }
}
