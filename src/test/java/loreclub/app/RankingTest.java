package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.leitura.InterpretadorExpressoesAritmeticas;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Interpreter: fórmula de pontuação configurável por clube
public class RankingTest {
    Usuario ana;
    Usuario bia;
    Clube clube;

    @BeforeEach
    void setUp() {
        ana = new Usuario("Ana");
        bia = new Usuario("Bia");
        clube = ana.criarClube("Clássicos", "Livro", true);
        bia.entrar(clube);
        clube.escolherObra(ana, "Dom Casmurro");
        ana.concluirCapitulo(clube, 2);
        bia.concluirCapitulo(clube, 4);
        ana.comentar(clube, 1, "Capitu já aparece misteriosa", false);
        ana.comentar(clube, 2, "Bentinho é muito inseguro", false);
    }

    @Test
    void deveUsarFormulaPadrao() {
        // capitulosLidos * 2 + comentarios
        assertEquals(6.0, clube.calcularPontuacao(ana));
        assertEquals(8.0, clube.calcularPontuacao(bia));
    }

    @Test
    void deveMontarRanking() {
        assertEquals(List.of("1º Bia - 8.0 pts", "2º Ana - 6.0 pts"), clube.getRanking());
    }

    @Test
    void adminPodeMudarAFormula() {
        clube.setFormulaRanking(ana, "comentarios * 5 + capitulosLidos");
        assertEquals(12.0, clube.calcularPontuacao(ana));
        assertEquals(4.0, clube.calcularPontuacao(bia));
        assertEquals("1º Ana - 12.0 pts", clube.getRanking().get(0));
    }

    @Test
    void deveRecusarFormulaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> clube.setFormulaRanking(ana, "curtidas * 2"));
        assertEquals("capitulosLidos * 2 + comentarios", clube.getFormulaRanking());
    }

    @Test
    void soAdminPodeMudarAFormula() {
        assertThrows(IllegalStateException.class, () -> clube.setFormulaRanking(bia, "comentarios"));
    }

    @Test
    void interpretadorAvaliaDaEsquerdaParaADireita() {
        assertEquals(16.0, new InterpretadorExpressoesAritmeticas("3 + 5 * 2").interpretar());
    }
}
