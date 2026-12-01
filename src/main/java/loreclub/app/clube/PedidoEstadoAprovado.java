package loreclub.app.clube;

public class PedidoEstadoAprovado extends PedidoEstado {
    private PedidoEstadoAprovado() {
    }

    private static PedidoEstadoAprovado instance = new PedidoEstadoAprovado();

    public static PedidoEstadoAprovado getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Aprovado";
    }
}
