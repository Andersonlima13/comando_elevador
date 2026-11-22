package br.com.elevador.estado;

import br.com.elevador.dominio.GaiolaElevador;

public class ElevadorSubindo implements EstadoElevador {

    @Override
    public void subir(GaiolaElevador gaiola) {
        // TODO: fechar a porta e executar o deslocamento para cima.
    }

    @Override
    public void descer(GaiolaElevador gaiola) {
        // TODO: validar a mudança de sentido para descida.
    }

    @Override
    public void estadoAtual(GaiolaElevador gaiola) {
        // TODO: informar que a gaiola está subindo.
    }
}
