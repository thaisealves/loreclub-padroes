package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.obra.BuscaSerie;
import loreclub.app.obra.CapitulosAdapter;
import loreclub.app.obra.CapitulosEdicao;
import loreclub.app.obra.Edicao;
import loreclub.app.obra.FabricaFilme;
import loreclub.app.obra.FabricaLivro;
import loreclub.app.obra.FabricaSerie;
import loreclub.app.obra.IFabricaAbstrata;
import loreclub.app.obra.MetodoFabrica;
import loreclub.app.obra.Serie;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

// Factory Method + Abstract Factory + Bridge + Strategy + Adapter
public class CriacaoClubeTest {

    @Test
    void deveCriarFabricaPeloNomeDoTipo() {
        assertTrue(MetodoFabrica.getInstancia().criarFabrica("Livro") instanceof FabricaLivro);
        assertTrue(MetodoFabrica.getInstancia().criarFabrica("Serie") instanceof FabricaSerie);
        assertTrue(MetodoFabrica.getInstancia().criarFabrica("Filme") instanceof FabricaFilme);
    }

    @Test
    void deveRecusarTipoInexistente() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> MetodoFabrica.getInstancia().criarFabrica("Podcast"));
        assertEquals("Tipo de obra não encontrado", e.getMessage());
    }

    @Test
    void metodoFabricaDeveSerSingleton() {
        assertSame(MetodoFabrica.getInstancia(), MetodoFabrica.getInstancia());
    }

    @Test
    void fabricaDeveEntregarFamiliaCoerente() {
        IFabricaAbstrata fabrica = new FabricaSerie();
        assertTrue(fabrica.criarTipoObra() instanceof Serie);
        assertTrue(fabrica.criarBusca() instanceof BuscaSerie);
    }

    @Test
    void clubePublicoDeLivroDeveFalarEmCapitulo() {
        Usuario ana = new Usuario("Ana");
        Clube clube = ana.criarClube("Leitoras de Machado", "Livro", true);
        String msg = new Usuario("Bia").entrar(clube);
        assertEquals("Você entrou no clube Leitoras de Machado (livro). A discussão é por capítulo.", msg);
    }

    @Test
    void clubePrivadoDeSerieDeveGerarPedido() {
        Usuario ana = new Usuario("Ana");
        Clube clube = ana.criarClube("Maratona", "Serie", false);
        String msg = new Usuario("Bia").entrar(clube);
        assertEquals("Pedido enviado ao clube Maratona (série). Aguarde a aprovação de um admin.", msg);
        assertFalse(clube.isPublico());
    }

    @Test
    void clubeDeLivroDeveBuscarNaOpenLibraryEConverterPaginasEmCapitulos() {
        Usuario ana = new Usuario("Ana");
        Clube clube = ana.criarClube("Clássicos", "Livro", true);
        Edicao edicao = clube.escolherObra(ana, "dom casmurro");
        assertEquals("Dom Casmurro", edicao.getObra().getTitulo());
        assertEquals("Open Library", edicao.getOrigem());
        // 256 páginas / 25 por capítulo = 10,24 -> 11 capítulos
        assertEquals(11, edicao.getTotalCapitulos());
    }

    @Test
    void clubeDeSerieDeveBuscarNoTmdbComTemporada() {
        Usuario ana = new Usuario("Ana");
        Clube clube = ana.criarClube("Séries", "Serie", true);
        Edicao edicao = clube.escolherObra(ana, "Dark");
        assertEquals("TMDb", edicao.getOrigem());
        assertEquals(10, edicao.getTotalCapitulos());
        assertEquals("Episódio 1", edicao.getCapitulo(1).getTitulo());
    }

    @Test
    void clubeDeFilmeDeveTerUmUnicoLore() {
        Usuario ana = new Usuario("Ana");
        Clube clube = ana.criarClube("Cinema", "Filme", true);
        Edicao edicao = clube.escolherObra(ana, "Central do Brasil");
        assertEquals(1, edicao.getTotalCapitulos());
        assertEquals("Lore 1", edicao.getCapitulo(1).getTitulo());
    }

    @Test
    void naoDeveBuscarComTermoVazio() {
        Usuario ana = new Usuario("Ana");
        Clube clube = ana.criarClube("Clássicos", "Livro", true);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> clube.escolherObra(ana, " "));
        assertEquals("Termo de busca obrigatório", e.getMessage());
    }

    @Test
    void soAdminDeveEscolherObra() {
        Usuario ana = new Usuario("Ana");
        Usuario bia = new Usuario("Bia");
        Clube clube = ana.criarClube("Clássicos", "Livro", true);
        bia.entrar(clube);
        assertThrows(IllegalStateException.class, () -> clube.escolherObra(bia, "Dom Casmurro"));
    }

    @Test
    void adapterDeveArredondarParaCimaETerNoMinimoUmCapitulo() {
        CapitulosAdapter adapter = new CapitulosAdapter(new CapitulosEdicao());
        adapter.setPaginas(26);
        assertEquals(2, adapter.recuperarCapitulos());
        adapter.setPaginas(0);
        assertEquals(1, adapter.recuperarCapitulos());
    }
}
