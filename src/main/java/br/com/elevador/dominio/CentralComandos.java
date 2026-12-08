package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;


// essa central de comandos inteira precisa ser refatorada

public class CentralComandos implements RequisitarElevador {
    private final RegrasElevador regras;
    private RequisitarElevador servicoReal;
    private GaiolaElevador gaiola;
    private final int quantidadePavimentos;
    private final List<RequisicaoElevador> requisicoes;
    private final List<String> historicoInteracoes;

    public CentralComandos(RegrasElevador regras) {
        this(regras, null, RegrasElevador.NUMERO_PAVIMENTOS_PADRAO);
    }

    public CentralComandos(RegrasElevador regras, int quantidadePavimentos) {
        this(regras, null, quantidadePavimentos);
    }

    public CentralComandos(RegrasElevador regras, RequisitarElevador servicoReal) {
        this(regras, servicoReal,
                servicoReal instanceof GaiolaElevador
                        ? ((GaiolaElevador) servicoReal).getQuantidadePavimentos()
                        : RegrasElevador.NUMERO_PAVIMENTOS_PADRAO);
    }

    private CentralComandos(RegrasElevador regras, RequisitarElevador servicoReal,int quantidadePavimentos) {
        if (regras == null) {
            throw new IllegalArgumentException("RegrasElevador não pode ser nula.");
        }
        regras.validarQuantidadePavimentos(quantidadePavimentos);

        this.regras = regras;
        this.gaiola = servicoReal instanceof GaiolaElevador
                ? (GaiolaElevador) servicoReal
                : null;
        this.servicoReal = this.gaiola != null
                ? new RequisicaoElevador(this.gaiola)
                : servicoReal;
        this.quantidadePavimentos = quantidadePavimentos;
        this.requisicoes = new ArrayList<>();
        this.historicoInteracoes = new ArrayList<>();
    }

    private synchronized GaiolaElevador obterOuCriarGaiola() {
        if (gaiola != null) {
            return gaiola;
        }

        GaiolaElevador novaGaiola = new GaiolaElevador(quantidadePavimentos);
        this.gaiola = novaGaiola;
        this.servicoReal = new RequisicaoElevador(novaGaiola);
        historicoInteracoes.add("Cache miss: GaiolaElevador instanciada no proxy.");
        return novaGaiola;
    }

    public boolean temGaiolaInstanciada() {
        return gaiola != null;
    }

    @Override
    public synchronized void requisitarElevador(int andar) {
        requisitarElevador(null, andar);
    }

    public synchronized void requisitarElevador(String nomeUsuario, int andar) {
        registrarEscolhaDireta(nomeUsuario, andar);
        processarFilaPendente();
    }

    @Override
    public synchronized void chamarElevador(int andar, DirecaoElevador direcao) {
        chamarElevador(null, andar, direcao);
    }

    public synchronized void chamarElevador(String nomeUsuario, int andar,
                                              DirecaoElevador direcao) {
        registrarChamadaExterna(nomeUsuario, andar, direcao);
        processarFilaPendente();
    }

    public boolean registrarEscolhaDireta(int andar) {
        return registrarEscolhaDireta(null, andar);
    }

    public boolean registrarEscolhaDireta(String nomeUsuario, int andar) {
        return registrarRequisicao(nomeUsuario, andar, DirecaoElevador.PARADO,
                "Escolha direta de andar");
    }

    public boolean registrarChamadaExterna(int andar, DirecaoElevador direcao) {
        return registrarChamadaExterna(null, andar, direcao);
    }

    public boolean registrarChamadaExterna(String nomeUsuario, int andar,
                                           DirecaoElevador direcao) {
        if (direcao == null || direcao == DirecaoElevador.PARADO) {
            historicoInteracoes.add("Chamada externa inválida para andar " + andar
                    + " (direção ausente).");
            return false;
        }

        return registrarRequisicao(nomeUsuario, andar, direcao, "Chamada externa");
    }

    private boolean registrarRequisicao(String nomeUsuario, int andar, DirecaoElevador direcao, String origem) {
        GaiolaElevador instancia = gaiola;
        if (instancia == null) {
            instancia = obterOuCriarGaiola();
        }

        int ultimoAndar = instancia.getQuantidadePavimentos() - 1;
        if (!regras.validarAndar(andar, ultimoAndar)) {
            historicoInteracoes.add(origem + ": andar " + andar
                    + " rejeitado (fora do intervalo 0-" + ultimoAndar + ").");
            return false;
        }

        if (contemAndarNaFila(andar)) {
            historicoInteracoes.add(origem + ": andar " + andar
                    + " já está na fila e não foi duplicado.");
            return false;
        }

        requisicoes.add(new RequisicaoElevador(andar, direcao, nomeUsuario));
        String usuario = nomeUsuario == null ? "Usuário" : nomeUsuario;
        historicoInteracoes.add(usuario + " - " + origem + ": andar " + andar
                + " registrado com direção " + direcao + ".");
        return true;
    }

    private boolean contemAndarNaFila(int andar) {
        for (RequisicaoElevador requisicao : requisicoes) {
            if (requisicao.getAndar() == andar) {
                return true;
            }
        }
        return false;
    }

    public synchronized void processarFilaPendente() {
        if (gaiola == null || servicoReal == null || requisicoes.isEmpty()) {
            return;
        }

        if (gaiola.getEstadoAtual() != gaiola.getEstadoParado()) {
            historicoInteracoes.add("Cache hit: requisição mantida na fila enquanto o elevador está ativo.");
            return;
        }

        RequisicaoElevador requisicao = requisicoes.remove(0);
        if (requisicao.getDirecao() == DirecaoElevador.PARADO) {
            servicoReal.requisitarElevador(requisicao.getAndar());
        } else {
            servicoReal.chamarElevador(requisicao.getAndar(), requisicao.getDirecao());
        }
        historicoInteracoes.add("Solicitação atendida: " + requisicao.toString() + ".");

        while (!requisicoes.isEmpty() && gaiola.getEstadoAtual() == gaiola.getEstadoParado()) {
            RequisicaoElevador proxima = requisicoes.remove(0);
            if (proxima.getDirecao() == DirecaoElevador.PARADO) {
                servicoReal.requisitarElevador(proxima.getAndar());
            } else {
                servicoReal.chamarElevador(proxima.getAndar(), proxima.getDirecao());
            }
            historicoInteracoes.add("Solicitação atendida: " + proxima.toString() + ".");
        }
    }

    @Override
    public synchronized void abrirPorta() {
        if (servicoReal != null) {
            servicoReal.abrirPorta();
        }
    }

    @Override
    public synchronized void fecharPorta() {
        if (servicoReal != null) {
            servicoReal.fecharPorta();
        }
    }

    public RegrasElevador getRegras() {
        return regras;
    }

    public GaiolaElevador getGaiola() {
        return gaiola;
    }

    public RequisitarElevador getServicoReal() {
        return servicoReal;
    }

    public List<RequisicaoElevador> getRequisicoes() {
        return new ArrayList<>(requisicoes);
    }

    public List<String> getHistoricoInteracoes() {
        return new ArrayList<>(historicoInteracoes);
    }
}
