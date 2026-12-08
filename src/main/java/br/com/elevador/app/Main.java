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
        PainelNotificador painelNotificador = new PainelNotificador(central);
        ObservadorPainel observadorPainel = new ObservadorPainel();
        observadorPainel.adicionarSubscriber(painelNotificador);
        gaiola.adicionarObservador(observadorPainel);

        PainelComandos painelComandos = new PainelComandos(central, painelNotificador);

        Usuario usuario1 = new Usuario(1, "Usuário 1", 0);
        Usuario usuario2 = new Usuario(2, "Usuário 2", 0);

        painelComandos.escolherAndarDiretamente(usuario2, 7);
        painelComandos.chamarElevador(usuario1, 6, DirecaoElevador.DESCENDO);

        System.out.println("Usuário ID: " + usuario1.getId());
        System.out.println("Usuário: " + usuario1.getNome());
        System.out.println("Instância cacheada: " + central.temGaiolaInstanciada());
        System.out.println("Andar atual: " + painelComandos.getAndarAtual());
        System.out.println("Estado: " + painelComandos.getEstadoAtual());
        System.out.println("Direção: " + painelComandos.getDirecaoMovimento());
        System.out.println("Estado da porta: " + painelComandos.getPortaAtual());

        System.out.println("--- Histórico de interações no proxy/central ---");
        for (String evento : central.getHistoricoInteracoes()) {
            System.out.println(evento);
        }

        System.out.println("--- Fila restante ---");
        System.out.println(central.getRequisicoes());
        System.out.println("Painel: " + painelNotificador);
    }
}
