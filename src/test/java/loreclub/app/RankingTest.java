package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.leitura.Contexto;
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
    void multiplicacaoEDivisaoVemAntesDeSomaESubtracao() {
        // 5 * 2 = 10, depois 3 + 10 = 13 (e não (3 + 5) * 2 = 16)
        assertEquals(13.0, new InterpretadorExpressoesAritmeticas("3 + 5 * 2").interpretar());
        // 8 / 4 = 2, depois 10 - 2 = 8
        assertEquals(8.0, new InterpretadorExpressoesAritmeticas("10 - 8 / 4").interpretar());
        // mesma precedência: da esquerda para a direita, 10 - 4 = 6, 6 - 3 = 3
        assertEquals(3.0, new InterpretadorExpressoesAritmeticas("10 - 4 - 3").interpretar());
    }

    @Test
    void ordemDaFormulaNaoMudaOResultado() {
        // mesma fórmula padrão escrita ao contrário: Ana 2 + 2 * 2 = 6, Bia 0 + 4 * 2 = 8
        clube.setFormulaRanking(ana, "comentarios + capitulosLidos * 2");
        assertEquals(6.0, clube.calcularPontuacao(ana));
        assertEquals(8.0, clube.calcularPontuacao(bia));
    }

    @Test
    void mesmaArvoreAvaliadaComContextosDiferentes() {
        InterpretadorExpressoesAritmeticas formula = new InterpretadorExpressoesAritmeticas("capitulosLidos * 2 + comentarios");
        assertEquals(6.0, formula.interpretar(new Contexto().definir("capitulosLidos", 2).definir("comentarios", 2)));
        assertEquals(8.0, formula.interpretar(new Contexto().definir("capitulosLidos", 4).definir("comentarios", 0)));
    }

    @Test
    void deveRecusarFormulaMalFormada() {
        assertThrows(IllegalArgumentException.class, () -> clube.setFormulaRanking(ana, "comentarios *"));
        assertThrows(IllegalArgumentException.class, () -> clube.setFormulaRanking(ana, "2 3"));
        assertThrows(IllegalArgumentException.class, () -> clube.setFormulaRanking(ana, "comentarios % 2"));
        assertEquals("capitulosLidos * 2 + comentarios", clube.getFormulaRanking());
    }
}
