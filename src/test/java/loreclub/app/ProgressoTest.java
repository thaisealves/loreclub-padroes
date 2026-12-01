package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.leitura.ProgressoLeitura;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Memento: marcar capítulos e voltar atrás
public class ProgressoTest {
    Usuario ana;
    Clube clube;

    @BeforeEach
    void setUp() {
        ana = new Usuario("Ana");
        clube = ana.criarClube("Clássicos", "Livro", true);
        clube.escolherObra(ana, "Dom Casmurro");
    }

    @Test
    void deveSalvarCadaAvanco() {
        ana.concluirCapitulo(clube, 2);
        ana.concluirCapitulo(clube, 5);
        ProgressoLeitura progresso = clube.progressoDe(ana);
        assertEquals(5, progresso.getMaxCapituloConcluido());
        assertEquals(3, progresso.getEstados().size()); // 0, 2, 5
    }

    @Test
    void deveRestaurarProgressoMarcadoPorEngano() {
        ana.concluirCapitulo(clube, 2);
        ana.concluirCapitulo(clube, 9); // engano: ia marcar o 3
        ProgressoLeitura progresso = clube.progressoDe(ana);
        assertTrue(progresso.capituloDestravado(9));

        progresso.restauraEstado(1);
        assertEquals(2, progresso.getMaxCapituloConcluido());
        assertFalse(progresso.capituloDestravado(9)); // spoilers travados de novo
    }

    @Test
    void naoDeveRestaurarIndiceInvalido() {
        ProgressoLeitura progresso = clube.progressoDe(ana);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> progresso.restauraEstado(3));
        assertEquals("Índice inválido", e.getMessage());
    }

    @Test
    void naoDeveConcluirCapituloInexistente() {
        assertThrows(IllegalArgumentException.class, () -> ana.concluirCapitulo(clube, 12));
    }

    @Test
    void naoDeveVoltarProgressoSemMemento() {
        ana.concluirCapitulo(clube, 4);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> ana.concluirCapitulo(clube, 3));
        assertEquals("Capítulo já concluído", e.getMessage());
    }

    @Test
    void naoMembroNaoTemProgresso() {
        assertThrows(IllegalStateException.class, () -> new Usuario("Zé").concluirCapitulo(clube, 1));
    }
}
