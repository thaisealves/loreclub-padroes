package loreclub.app;

import loreclub.app.clube.ClubePrivado;
import loreclub.app.clube.PedidoEstadoAprovado;
import loreclub.app.clube.PedidoEstadoCancelado;
import loreclub.app.clube.PedidoEstadoPendente;
import loreclub.app.clube.PedidoEstadoRecusado;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// State + Observer no pedido de entrada em clube privado
public class EntradaClubeTest {
    Usuario ana;
    Usuario bia;
    ClubePrivado clube;

    @BeforeEach
    void setUp() {
        ana = new Usuario("Ana");
        bia = new Usuario("Bia");
        clube = (ClubePrivado) ana.criarClube("Clube Fechado", "Livro", false);
        bia.entrar(clube);
    }

    @Test
    void pedidoDeveIniciarPendente() {
        assertEquals(PedidoEstadoPendente.getInstance(), clube.getPedido(bia).getEstado());
        assertFalse(clube.isMembro(bia));
    }

    @Test
    void aprovarDeveTornarMembroENotificar() {
        clube.aprovarPedido(ana, bia);
        assertEquals(PedidoEstadoAprovado.getInstance(), clube.getPedido(bia).getEstado());
        assertTrue(clube.isMembro(bia));
        assertTrue(bia.getClubes().contains(clube));
        assertEquals("Seu pedido no clube Clube Fechado está Aprovado.", bia.getUltimaNotificacao());
    }

    @Test
    void recusarNaoDeveTornarMembro() {
        clube.recusarPedido(ana, bia);
        assertEquals(PedidoEstadoRecusado.getInstance(), clube.getPedido(bia).getEstado());
        assertFalse(clube.isMembro(bia));
        assertEquals("Seu pedido no clube Clube Fechado está Recusado.", bia.getUltimaNotificacao());
    }

    @Test
    void usuarioPodeCancelarOProprioPedido() {
        clube.cancelarPedido(bia);
        assertEquals(PedidoEstadoCancelado.getInstance(), clube.getPedido(bia).getEstado());
        assertFalse(clube.isMembro(bia));
    }

    @Test
    void soAdminPodeAprovar() {
        Usuario caio = new Usuario("Caio");
        assertThrows(IllegalStateException.class, () -> clube.aprovarPedido(caio, bia));
    }

    @Test
    void naoDevePedirDuasVezesEnquantoPendente() {
        assertThrows(IllegalArgumentException.class, () -> bia.entrar(clube));
    }

    @Test
    void depoisDeRecusadoPodePedirDeNovo() {
        clube.recusarPedido(ana, bia);
        bia.entrar(clube);
        assertEquals(PedidoEstadoPendente.getInstance(), clube.getPedido(bia).getEstado());
    }

    @Test
    void contaBanidaNaoPodePedirEntrada() {
        Usuario caio = new Usuario("Caio");
        caio.setBanido(true);
        assertThrows(IllegalStateException.class, () -> caio.entrar(clube));
    }
}
