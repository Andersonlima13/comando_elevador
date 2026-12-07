package br.com.elevador.app;

import br.com.elevador.apresentacao.PainelComandos;
import br.com.elevador.apresentacao.PainelNotificador;
import br.com.elevador.apresentacao.Usuario;
import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RegrasElevador;

public class Main {
    public static void main(String[] args) {
        RegrasElevador regras = RegrasElevador.getInstance();

        PainelNotificador painelNotificador = new PainelNotificador();

        GaiolaElevador gaiola = new GaiolaElevador(10, 0, true);
        CentralComandos central = new CentralComandos(regras, gaiola);

        PainelComandos painelComandos = new PainelComandos(central);

        Usuario usuario = new Usuario(1, "Usuário 1");

        // Fluxo inicial: cliente usa apenas a interface do proxy (PainelComandos).
        painelComandos.chamarParaSubir(0);
        painelComandos.requisitarElevador(5);
        painelComandos.escolherAndarDiretamente(7);
        painelComandos.chamarParaDescer(8);

        System.out.println("Instâncias iniciais criadas.");
        System.out.println("Gaiola no térreo, porta aberta e elevador parado.");
        System.out.println("Usuário ID: " + usuario.getId());
        System.out.println("Usuário: " + usuario.getNome());
        System.out.println("--- Histórico de interações no proxy/central ---");
        for (String evento : central.getHistoricoInteracoes()) {
            System.out.println(evento);
        }
        System.out.println("--- Fila inicial de requisições ---");
        System.out.println(central.getRequisicoes());
    }
}
