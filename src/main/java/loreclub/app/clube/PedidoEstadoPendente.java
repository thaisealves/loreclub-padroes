package loreclub.app.clube;

public class PedidoEstadoPendente extends PedidoEstado {
    private PedidoEstadoPendente() {
    }

    private static PedidoEstadoPendente instance = new PedidoEstadoPendente();

    public static PedidoEstadoPendente getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Pendente";
    }

    @Override
    public void aprovar(PedidoEntrada pedido) {
        pedido.setEstado(PedidoEstadoAprovado.getInstance());
    }

    @Override
    public void recusar(PedidoEntrada pedido) {
        pedido.setEstado(PedidoEstadoRecusado.getInstance());
    }

    @Override
    public void cancelar(PedidoEntrada pedido) {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
    }
}
