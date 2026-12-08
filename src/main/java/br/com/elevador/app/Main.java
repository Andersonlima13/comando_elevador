package br.com.elevador.app;

import br.com.elevador.apresentacao.PainelComandos;
import br.com.elevador.apresentacao.PainelNotificador;
import br.com.elevador.apresentacao.Usuario;
import br.com.elevador.dominio.CabineElevador;
import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RegrasElevador;
import br.com.elevador.observador.ObservadorPainel;

public class Main {
    public static void main(String[] args) {
        RegrasElevador regras = RegrasElevador.getInstance();

        GaiolaElevador gaiola = new CabineElevador(10);
        CentralComandos central = new CentralComandos(regras, gaiola);
        PainelNotificador painelNotificador = new PainelNotificador();
        ObservadorPainel observadorPainel = new ObservadorPainel();
        PainelComandos painelComandos = new PainelComandos(
                central, observadorPainel, painelNotificador);
        gaiola.adicionarObservador(painelComandos);

        Usuario usuario1 = new Usuario(1, "Usuário 1");
        Usuario usuario2 = new Usuario(2, "Usuário 2");

        painelComandos.escolherAndarDiretamente(usuario2, 7);
        painelComandos.chamarElevador(usuario1, 6, DirecaoElevador.DESCENDO);

        System.out.println("Usuário ID: " + usuario1.getId());
        System.out.println("Usuário: " + usuario1.getNome());
        System.out.println("Instância cacheada: " + central.temGaiolaInstanciada());
        System.out.println("Andar atual: " + gaiola.getAndarAtual());
        System.out.println("Estado da porta: " + gaiola.getPorta());

        System.out.println("--- Histórico de interações no proxy/central ---");
        for (String evento : central.getHistoricoInteracoes()) {
            System.out.println(evento);
        }

        System.out.println("--- Fila restante ---");
        System.out.println(central.getRequisicoes());

        painelComandos.atualizarPainel(gaiola);
        System.out.println("Painel: " + painelComandos.getPainelNotificador());
    }
}
