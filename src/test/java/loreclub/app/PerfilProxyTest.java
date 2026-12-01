package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.usuario.Perfil;
import loreclub.app.usuario.PerfilProxy;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PerfilProxyTest {
    Usuario ana;
    Usuario bia;
    Clube publico;
    Clube privado;

    @BeforeEach
    void setUp() {
        ana = new Usuario("Ana");
        bia = new Usuario("Bia");
        publico = ana.criarClube("Clube Aberto", "Livro", true);
        privado = ana.criarClube("Clube Secreto", "Livro", false);
        BD.addPerfil(new Perfil(1, ana, "Leitora de clássicos"));
    }

    private List<String> nomes(List<Clube> clubes) {
        return clubes.stream().map(Clube::getNome).toList();
    }

    @Test
    void naoDeveCarregarAntesDeUsar() {
        PerfilProxy proxy = new PerfilProxy(1);
        assertFalse(proxy.isCarregado());
        assertEquals(List.of("Ana", "Leitora de clássicos"), proxy.obterPerfilPublico());
        assertTrue(proxy.isCarregado());
    }

    @Test
    void donoDoPerfilVeTodosOsClubes() {
        assertEquals(List.of("Clube Aberto", "Clube Secreto"), nomes(new PerfilProxy(1).obterClubes(ana)));
    }

    @Test
    void outraPessoaNaoVeClubePrivado() {
        assertEquals(List.of("Clube Aberto"), nomes(new PerfilProxy(1).obterClubes(bia)));
    }

    @Test
    void objetoRealNaoFiltra() {
        assertEquals(2, new Perfil(1).obterClubes(bia).size());
    }

    @Test
    void perfilInexistente() {
        assertThrows(IllegalArgumentException.class, () -> new PerfilProxy(99).obterPerfilPublico());
    }
}
