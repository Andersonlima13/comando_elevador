package br.com.elevador.dominio;

import java.util.ArrayList;
import java.util.List;

public class CentralComandos implements RequisitarElevador {
    private final RegrasElevador regras;
    private final GaiolaElevador gaiola;
    private final List<RequisicaoElevador> requisicoes;

    public CentralComandos(RegrasElevador regras, GaiolaElevador gaiola) {
        this.regras = regras;
        this.gaiola = gaiola;
        this.requisicoes = new ArrayList<>();
    }

    @Override
    public void requisitarElevador(int andar) {
        // TODO: delegar para RegrasElevador e adicionar destino interno, sem
        // cancelamento.
    }

    @Override
    public void chamarElevador(int andar, DirecaoElevador direcao) {
        // TODO: registrar chamada externa com andar e direção.
    }

    public RegrasElevador getRegras() {
        return regras;
    }

    public GaiolaElevador getGaiola() {
        return gaiola;
    }

    public List<RequisicaoElevador> getRequisicoes() {
        return new ArrayList<>(requisicoes);
    }
}
