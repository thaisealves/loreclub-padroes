package loreclub.app.clube;

// State: cada estado sabe quais transições são permitidas
public abstract class PedidoEstado {
    public abstract String getEstado();

    public void aprovar(PedidoEntrada pedido) {
        throw new IllegalStateException("Não é possível aprovar um pedido " + getEstado() + ".");
    }

    public void recusar(PedidoEntrada pedido) {
        throw new IllegalStateException("Não é possível recusar um pedido " + getEstado() + ".");
    }

    public void cancelar(PedidoEntrada pedido) {
        throw new IllegalStateException("Não é possível cancelar um pedido " + getEstado() + ".");
    }
}
