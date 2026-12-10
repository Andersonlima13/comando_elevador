package br.com.elevador.app;

import br.com.elevador.apresentacao.PainelComandos;
import br.com.elevador.apresentacao.PainelNotificador;
import br.com.elevador.apresentacao.Usuario;
import br.com.elevador.dominio.CentralComandos;
import br.com.elevador.dominio.GaiolaElevador;
import br.com.elevador.dominio.RegrasElevador;
import br.com.elevador.dominio.RequisicaoElevador;
import br.com.elevador.observador.ObservadorPainel;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    
    public static void main(String[] args) {
        RegrasElevador regras = RegrasElevador.getInstance();

        System.out.println("=== Central de Comando do Elevador ===");

        int idUsuario = lerInteiro("Informe o ID do usuário: ");
        System.out.print("Informe o nome do usuário: ");
        String nomeUsuario = SCANNER.nextLine().trim();
        int andarAtualUsuario = lerInteiro("Informe o andar atual do usuário: ");

        Usuario usuario = new Usuario(idUsuario,
                nomeUsuario.isEmpty() ? "Usuário" : nomeUsuario,
                andarAtualUsuario);

        int quantidadePavimentos = lerInteiro(
                "Nenhum elevador ativo. Informe a quantidade de pavimentos: ");

        CentralComandos central;
        try {
            central = new CentralComandos(regras, quantidadePavimentos);
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro: " + erro.getMessage());
            return;
        }

        PainelNotificador painelNotificador = new PainelNotificador(central);
        ObservadorPainel observadorPainel = new ObservadorPainel();
        observadorPainel.adicionarSubscriber(painelNotificador);

        PainelComandos painelComandos = new PainelComandos(central, painelNotificador);

        GaiolaElevador gaiola = central.garantirGaiolaInstanciada();
        gaiola.adicionarObservador(observadorPainel);
        painelNotificador.configurarImpressaoAlteracoes(true);
        painelNotificador.atualizarPainel(gaiola);

        System.out.println("Elevador instanciado: " + quantidadePavimentos
                + " pavimentos.");
        System.out.println("Usuário: ID=" + usuario.getId()
                + ", nome=" + usuario.getNome()
                + ", andarAtual=" + usuario.getAndarAtual());

        while (true) {
            imprimirFila(painelComandos);

            int andarDestino = lerInteiro("Informe o andar de destino: ");

            try {
                painelComandos.escolherAndarDiretamente(usuario, andarDestino);
                System.out.println("Usuário " + usuario.getNome()
                        + " chegou ao destino: andar " + andarDestino + ".");
            } catch (IllegalArgumentException erro) {
                System.out.println("Requisição rejeitada: " + erro.getMessage());
            }

            System.out.print("Deseja fazer outra solicitação? (s/n): ");
            String continuar = SCANNER.nextLine().trim().toLowerCase();
            if (!continuar.equals("s") && !continuar.equals("sim")) {
                break;
            }
        }

        System.out.println("Fila final:");
        imprimirFila(painelComandos);
        System.out.println("Estado final do painel: " + painelNotificador);
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException erro) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static void imprimirFila(PainelComandos painelComandos) {
        System.out.println("--- Fila de requisições ---");
        java.util.List<RequisicaoElevador> fila = painelComandos.getFila();
        if (fila.isEmpty()) {
            System.out.println("Nenhuma solicitação pendente.");
            return;
        }
        for (RequisicaoElevador requisicao : fila) {
            System.out.println(requisicao);
        }
    }
}
