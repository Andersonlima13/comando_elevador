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
        gaiola.adicionarObservador(painelNotificador);
        CentralComandos central = new CentralComandos(regras, gaiola);

        PainelComandos painelComandos = new PainelComandos(central);

        Usuario usuario = new Usuario("Usuário 1", 1);

        System.out.println("Instâncias iniciais criadas.");
        System.out.println("Gaiola no térreo, porta aberta e elevador parado.");
        System.out.println("Usuário: " + usuario.getNome() + " (ID " + usuario.getId() + ")");

        usuario.selecionarAndar(3, painelComandos);

        System.out.println("Usuário: " + usuario.getNome());
        System.out.println("Andar atual: " + gaiola.getAndarAtual());
        System.out.println("Estado da porta: " + gaiola.getPorta());
    }
}
