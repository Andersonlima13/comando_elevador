package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;



public class CentralComandos implements RequisitarElevador {
    private final RegrasElevador regras;
    private RequisitarElevador servicoReal;
    private GaiolaElevador gaiola;
    private final Integer quantidadePavimentos;
    private final List<RequisicaoElevador> requisicoes;
    private final List<String> historicoInteracoes;

    public CentralComandos(RegrasElevador regras, Integer quantidadePavimentos) {
        if (regras == null) {
            throw new IllegalArgumentException("RegrasElevador não pode ser nula.");
        }
        regras.validarQuantidadePavimentos(quantidadePavimentos);

        this.regras = regras;
        this.quantidadePavimentos = quantidadePavimentos;
        this.gaiola = null;
        this.servicoReal = null;
        this.requisicoes = new ArrayList<>();
        this.historicoInteracoes = new ArrayList<>();
    }

    public CentralComandos(RegrasElevador regras, GaiolaElevador gaiola) {
        if (regras == null) {
            throw new IllegalArgumentException("RegrasElevador não pode ser nula.");
        }
        if (gaiola == null) {
            throw new IllegalArgumentException("GaiolaElevador não pode ser nula.");
        }

        regras.validarQuantidadePavimentos(gaiola.getQuantidadePavimentos());
        this.regras = regras;
        this.gaiola = gaiola;
        this.quantidadePavimentos = gaiola.getQuantidadePavimentos();
        this.servicoReal = new ServicoElevador(gaiola);
        this.requisicoes = new ArrayList<>();
        this.historicoInteracoes = new ArrayList<>();
    }

    public boolean temGaiolaInstanciada() {
        return gaiola != null;
    }

    @Override
    public synchronized void requisitarElevador(int andar) {
        requisitarElevador(null, andar);
    }

    public synchronized void requisitarElevador(String nomeUsuario, int andar) {
        garantirGaiolaInstanciada();
        registrarEscolhaDireta(nomeUsuario, andar);
        processarFilaPendente();
    }

    @Override
    public synchronized void chamarElevador(int andar, DirecaoElevador direcao) {
        chamarElevador(null, andar, direcao);
    }

    public synchronized void chamarElevador(String nomeUsuario, int andar,
                                              DirecaoElevador direcao) {
        garantirGaiolaInstanciada();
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
        GaiolaElevador instancia = garantirGaiolaInstanciada();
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

        requisicoes.add(new RequisicaoElevador(
                gaiola, nomeUsuario, gaiola.getAndarAtual(), andar, direcao));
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


// refatorar esse metodo
    public synchronized void processarFilaPendente() {
        if (requisicoes.isEmpty()) {
            return;
        }
        garantirGaiolaInstanciada();
        if (gaiola == null || servicoReal == null) {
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

    public synchronized boolean registrarRequisicaoElevador(RequisicaoElevador requisicao) {
        if (requisicao == null) {
            historicoInteracoes.add("Requisição inválida: objeto nulo.");
            return false;
        }

        int ultimoAndar = gaiola.getQuantidadePavimentos() - 1;
        if (!regras.validarAndar(requisicao.getAndarDesejado(), ultimoAndar)) {
            historicoInteracoes.add("Requisição " + requisicao.getId()
                    + ": andar " + requisicao.getAndarDesejado()
                    + " rejeitado (fora do intervalo 0-" + ultimoAndar + ").");
            return false;
        }

        requisicoes.add(requisicao);
        historicoInteracoes.add("Requisição " + requisicao.getId()
                + " registrada para " + requisicao.getNomeUsuario()
                + " no andar " + requisicao.getAndarDesejado() + ".");
        return true;
    }

    public synchronized GaiolaElevador garantirGaiolaInstanciada() {
        if (gaiola != null) {
            return gaiola;
        }

        regras.validarQuantidadePavimentos(quantidadePavimentos);
        GaiolaElevador novaGaiola = new CabineElevador(quantidadePavimentos);
        this.gaiola = novaGaiola;
        this.servicoReal = new ServicoElevador(novaGaiola);
        historicoInteracoes.add("Cache miss: CabineElevador instanciada com "
                + quantidadePavimentos + " pavimentos.");
        return novaGaiola;
    }

    public synchronized void atenderRequisicaoElevador(RequisicaoElevador requisicao) {
        if (requisicao == null || servicoReal == null) {
            return;
        }

        requisicoes.remove(requisicao);

        if (requisicao.getDirecao() == DirecaoElevador.PARADO) {
            servicoReal.requisitarElevador(requisicao.getAndarDesejado());
        } else {
            servicoReal.chamarElevador(requisicao.getAndarDesejado(),
                    requisicao.getDirecao());
        }
        historicoInteracoes.add("Solicitação atendida: " + requisicao + ".");
    }
}
