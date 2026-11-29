package br.com.elevador.dominio;

public interface RequisitarElevador {
    void requisitarElevador(int andar);

    void chamarElevador(int andar, DirecaoElevador direcao);

    void abrirPorta();

    void fecharPorta();
}
