package loreclub.app.clube;

import loreclub.app.obra.FabricaLivro;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Todas as transições do diagrama de estados
public class PedidoEstadoTest {
    PedidoEntrada pedido;

    @BeforeEach
    void setUp() {
        ClubePrivado clube = new ClubePrivado("Clube", new FabricaLivro(), new Usuario("Ana"));
        pedido = new PedidoEntrada(new Usuario("Bia"), clube);
    }

    // Pendente
    @Test
    void deveAprovarPendente() {
        pedido.setEstado(PedidoEstadoPendente.getInstance());
        pedido.aprovar();
        assertEquals(PedidoEstadoAprovado.getInstance(), pedido.getEstado());
    }

    @Test
    void deveRecusarPendente() {
        pedido.setEstado(PedidoEstadoPendente.getInstance());
        pedido.recusar();
        assertEquals(PedidoEstadoRecusado.getInstance(), pedido.getEstado());
    }

    @Test
    void deveCancelarPendente() {
        pedido.setEstado(PedidoEstadoPendente.getInstance());
        pedido.cancelar();
        assertEquals(PedidoEstadoCancelado.getInstance(), pedido.getEstado());
    }

    // Aprovado
    @Test
    void naoDeveAprovarAprovado() {
        pedido.setEstado(PedidoEstadoAprovado.getInstance());
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> pedido.aprovar());
        assertEquals("Não é possível aprovar um pedido Aprovado.", e.getMessage());
    }

    @Test
    void naoDeveRecusarAprovado() {
        pedido.setEstado(PedidoEstadoAprovado.getInstance());
        assertThrows(IllegalStateException.class, () -> pedido.recusar());
        assertEquals(PedidoEstadoAprovado.getInstance(), pedido.getEstado());
    }

    @Test
    void naoDeveCancelarAprovado() {
        pedido.setEstado(PedidoEstadoAprovado.getInstance());
        assertThrows(IllegalStateException.class, () -> pedido.cancelar());
    }

    // Recusado
    @Test
    void naoDeveAprovarRecusado() {
        pedido.setEstado(PedidoEstadoRecusado.getInstance());
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> pedido.aprovar());
        assertEquals("Não é possível aprovar um pedido Recusado.", e.getMessage());
    }

    @Test
    void naoDeveRecusarRecusado() {
        pedido.setEstado(PedidoEstadoRecusado.getInstance());
        assertThrows(IllegalStateException.class, () -> pedido.recusar());
    }

    @Test
    void naoDeveCancelarRecusado() {
        pedido.setEstado(PedidoEstadoRecusado.getInstance());
        assertThrows(IllegalStateException.class, () -> pedido.cancelar());
    }

    // Cancelado
    @Test
    void naoDeveAprovarCancelado() {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> pedido.aprovar());
        assertEquals("Não é possível aprovar um pedido Cancelado.", e.getMessage());
    }

    @Test
    void naoDeveRecusarCancelado() {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        assertThrows(IllegalStateException.class, () -> pedido.recusar());
    }

    @Test
    void naoDeveCancelarCancelado() {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        assertThrows(IllegalStateException.class, () -> pedido.cancelar());
    }

    @Test
    void estadosDevemSerSingletons() {
        assertSame(PedidoEstadoPendente.getInstance(), PedidoEstadoPendente.getInstance());
    }
}
