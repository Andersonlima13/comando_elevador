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
        GaiolaElevador gaiola = new GaiolaElevador(10);

        PainelNotificador painelNotificador = new PainelNotificador();
        gaiola.adicionarObservador(painelNotificador);

        CentralComandos central = new CentralComandos(regras, gaiola);
        PainelComandos painelComandos = new PainelComandos(central);

        Usuario usuario = new Usuario("Usuário 1", painelComandos);

        System.out.println("Instâncias iniciais criadas.");
        System.out.println("Gaiola no térreo, porta aberta e elevador parado.");
        System.out.println("Usuário: " + usuario.getNome());
    }
}
