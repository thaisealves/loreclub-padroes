package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.leitura.Leitura;
import loreclub.app.leitura.ProgressoLeitura;
import loreclub.app.obra.Agrupamento;
import loreclub.app.obra.Capitulo;
import loreclub.app.obra.Edicao;
import loreclub.app.obra.Obra;
import loreclub.app.obra.ObraFactory;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

// Flyweight + Composite + Iterator + Prototype
public class ObraTest {

    @Test
    void mesmaObraDeveSerCompartilhadaIgnorandoCaixaEAcento() {
        Obra a = ObraFactory.getObra("Memórias Póstumas", "Machado de Assis", "Livro");
        Obra b = ObraFactory.getObra("memorias postumas", "MACHADO DE ASSIS", "Livro");
        assertSame(a, b);
    }

    @Test
    void obraDeTipoDiferenteNaoDeveSerCompartilhada() {
        Obra livro = ObraFactory.getObra("Duna", "Frank Herbert", "Livro");
        Obra filme = ObraFactory.getObra("Duna", "Frank Herbert", "Filme");
        assertNotSame(livro, filme);
    }

    @Test
    void clubesDiferentesDevemApontarParaAMesmaObra() {
        Usuario ana = new Usuario("Ana");
        Clube c1 = ana.criarClube("Clube 1", "Livro", true);
        Clube c2 = ana.criarClube("Clube 2", "Livro", false);
        c1.escolherObra(ana, "O Hobbit");
        int totalAntes = ObraFactory.getTotalObras();
        c2.escolherObra(ana, "O Hobbit");
        assertEquals(totalAntes, ObraFactory.getTotalObras());
        assertSame(c1.getEdicaoAtual().getObra(), c2.getEdicaoAtual().getObra());
    }

    private Edicao edicaoEmPartes() {
        Obra obra = ObraFactory.getObra("O Senhor dos Anéis", "J. R. R. Tolkien", "Livro");
        Agrupamento parte1 = new Agrupamento("Livro I");
        parte1.adicionar(new Capitulo("Uma festa muito esperada"));
        parte1.adicionar(new Capitulo("A sombra do passado"));
        Agrupamento parte2 = new Agrupamento("Livro II");
        parte2.adicionar(new Capitulo("Muitos encontros"));
        Agrupamento raiz = new Agrupamento("A Sociedade do Anel");
        raiz.adicionar(parte1);
        raiz.adicionar(parte2);
        return new Edicao(obra, raiz, "manual");
    }

    @Test
    void compositeDeveSomarCapitulosDeTodasAsPartes() {
        Edicao edicao = edicaoEmPartes();
        assertEquals(3, edicao.getTotalCapitulos());
        assertEquals("A Sociedade do Anel\n"
                + "Livro I\n- Uma festa muito esperada\n- A sombra do passado\n"
                + "Livro II\n- Muitos encontros\n", edicao.getEstrutura().getDescricao());
    }

    @Test
    void iteratorDevePercorrerCapitulosEmOrdemSemExporAsPartes() {
        Edicao edicao = edicaoEmPartes();
        assertEquals(3, Leitura.contarTotalCapitulos(edicao));
        ProgressoLeitura progresso = new ProgressoLeitura(edicao);
        progresso.concluirAte(1);
        assertEquals(List.of(
                "1. Uma festa muito esperada (lido)",
                "2. A sombra do passado (atual)",
                "3. Muitos encontros (travado)"), Leitura.listarCapitulos(progresso));
    }

    @Test
    void cloneDeveCopiarCapitulosECompartilharAObra() {
        Edicao original = edicaoEmPartes();
        Edicao copia = original.clone();
        copia.setOrigem("Versão do Clube 2");
        copia.getEstrutura().adicionar(new Capitulo("Apêndice"));

        assertNotSame(original.getEstrutura(), copia.getEstrutura());
        assertSame(original.getObra(), copia.getObra());
        assertEquals(3, original.getTotalCapitulos());
        assertEquals(4, copia.getTotalCapitulos());
        assertEquals("manual", original.getOrigem());
    }

    @Test
    void ajustarEdicaoNumClubeNaoDeveAfetarOutroClube() {
        Usuario ana = new Usuario("Ana");
        Usuario caio = new Usuario("Caio");
        Clube c1 = ana.criarClube("Clube 1", "Livro", true);
        Clube c2 = caio.criarClube("Clube 2", "Livro", true);
        Edicao edicao = c1.escolherObra(ana, "Torto Arado");
        c2.trocarEdicao(caio, edicao);

        Edicao corrigida = c2.getEdicaoAtual().clone();
        corrigida.getEstrutura().adicionar(new Capitulo("Capítulo 12"));
        c2.trocarEdicao(caio, corrigida);

        assertEquals(11, c1.getEdicaoAtual().getTotalCapitulos());
        assertEquals(12, c2.getEdicaoAtual().getTotalCapitulos());
    }
}
