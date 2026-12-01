package loreclub.app.clube;

import loreclub.app.usuario.Usuario;

import java.util.Observable;

// State (contexto) + Observer (sujeito)
public class PedidoEntrada extends Observable {
    private Usuario usuario;
    private ClubePrivado clube;
    private PedidoEstado estado;

    public PedidoEntrada(Usuario usuario, ClubePrivado clube) {
        this.usuario = usuario;
        this.clube = clube;
        this.estado = PedidoEstadoPendente.getInstance();
    }

    void setEstado(PedidoEstado estado) {
        this.estado = estado;
        setChanged();
        notifyObservers();
    }

    public void aprovar() {
        estado.aprovar(this);
    }

    public void recusar() {
        estado.recusar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public PedidoEstado getEstado() {
        return estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public ClubePrivado getClube() {
        return clube;
    }
}
