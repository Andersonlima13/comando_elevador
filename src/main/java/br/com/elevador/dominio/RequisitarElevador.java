package br.com.elevador.dominio;

public interface RequisitarElevador {
    void chamarElevador(int andar, DirecaoElevador direcao);

    void requisitarElevador(int andar);

    void abrirPorta();

    void fecharPorta();
}
