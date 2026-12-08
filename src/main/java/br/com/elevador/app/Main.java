package br.com.elevador.app;

import br.com.elevador.apresentacao.PainelComandos;
import br.com.elevador.apresentacao.PainelNotificador;
import br.com.elevador.apresentacao.Usuario;
import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.DirecaoElevador;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RegrasElevador;

public class Main {
    public static void main(String[] args) {
        RegrasElevador regras = RegrasElevador.getInstance();

        GaiolaElevador gaiola = new GaiolaElevador(10);
        CentralComandos central = new CentralComandos(regras, gaiola);
        PainelComandos painelComandos = new PainelComandos(central);
        Usuario usuario1 = new Usuario(1, "Usuário 1");
        Usuario usuario2 = new Usuario(2, "Usuário 2");

        painelComandos.escolherAndarDiretamente(usuario1, 5);

        PainelNotificador painelNotificador = new PainelNotificador();
        gaiola.adicionarObservador(painelNotificador);

        painelComandos.escolherAndarDiretamente(usuario2, 7);
        painelComandos.chamarElevador(usuario1, 6, DirecaoElevador.DESCENDO);

        try {
            painelComandos.escolherAndarDiretamente(usuario1, 10);
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro esperado: " + erro.getMessage());
        }

        try {
            painelComandos.escolherAndarDiretamente(usuario1, -1);
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro esperado: " + erro.getMessage());
        }

        try {
            new GaiolaElevador(null);
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro esperado: " + erro.getMessage());
        }

        try {
            new GaiolaElevador(0);
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro esperado: " + erro.getMessage());
        }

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
    }
}
