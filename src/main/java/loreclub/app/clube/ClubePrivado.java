package loreclub.app.clube;

import loreclub.app.obra.IFabricaAbstrata;
import loreclub.app.usuario.Usuario;

import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

// Clube privado: entrar vira um pedido (State) que o clube observa (Observer)
public class ClubePrivado extends Clube implements Observer {
    private Map<Usuario, PedidoEntrada> pedidos = new HashMap<>();

    public ClubePrivado(String nome, IFabricaAbstrata fabrica, Usuario dono) {
        super(nome, fabrica, dono);
    }

    public boolean isPublico() {
        return false;
    }

    public String entrar(Usuario usuario) {
        verificarSeNaoEMembro(usuario);
        PedidoEntrada anterior = pedidos.get(usuario);
        if (anterior != null && anterior.getEstado() == PedidoEstadoPendente.getInstance()) {
            throw new IllegalArgumentException("Usuário " + usuario.getNome() + " já possui pedido pendente.");
        }
        PedidoEntrada pedido = new PedidoEntrada(usuario, this);
        pedido.addObserver(usuario);
        pedido.addObserver(this);
        pedidos.put(usuario, pedido);
        return "Pedido enviado ao clube " + this.nome + " (" + this.tipoObra.nomeDoItem() + "). "
                + "Aguarde a aprovação de um admin.";
    }

    public PedidoEntrada getPedido(Usuario usuario) {
        return pedidos.get(usuario);
    }

    public void aprovarPedido(Usuario admin, Usuario usuario) {
        verificarAdmin(admin);
        buscarPedido(usuario).aprovar();
    }

    public void recusarPedido(Usuario admin, Usuario usuario) {
        verificarAdmin(admin);
        buscarPedido(usuario).recusar();
    }

    public void cancelarPedido(Usuario usuario) {
        buscarPedido(usuario).cancelar();
    }

    private PedidoEntrada buscarPedido(Usuario usuario) {
        PedidoEntrada pedido = pedidos.get(usuario);
        if (pedido == null) {
            throw new IllegalArgumentException("Usuário " + usuario.getNome() + " não possui pedido.");
        }
        return pedido;
    }

    @Override
    public void update(Observable o, Object arg) {
        PedidoEntrada pedido = (PedidoEntrada) o;
        if (pedido.getEstado() == PedidoEstadoAprovado.getInstance()) {
            adicionarMembro(pedido.getUsuario());
        }
    }
}
