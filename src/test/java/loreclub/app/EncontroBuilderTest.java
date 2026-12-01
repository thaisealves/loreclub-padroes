package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.clube.Encontro;
import loreclub.app.clube.EncontroBuilder;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EncontroBuilderTest {
    Usuario ana;
    Clube clube;

    @BeforeEach
    void setUp() {
        ana = new Usuario("Ana");
        clube = ana.criarClube("Clássicos", "Livro", true);
        clube.escolherObra(ana, "Dom Casmurro");
    }

    @Test
    void deveMontarEncontroOnline() {
        Encontro encontro = new EncontroBuilder()
                .setClube(clube)
                .setData(LocalDate.of(2026, 12, 10))
                .setHorario("20h")
                .setLinkReuniao("meet.exemplo/clube")
                .setCapituloMeta(5)
                .setPerguntasDiscussao("Capitu traiu?")
                .build();
        clube.agendarEncontro(ana, encontro);
        assertEquals(1, clube.getEncontros().size());
        assertEquals(5, encontro.getCapituloMeta());
        assertNull(encontro.getLocal());
    }

    @Test
    void naoDeveMontarSemData() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new EncontroBuilder().setClube(clube).setLocal("Biblioteca").setCapituloMeta(1).build());
        assertEquals("Data inválida", e.getMessage());
    }

    @Test
    void naoDeveMontarComCapituloMetaForaDaEdicao() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new EncontroBuilder().setClube(clube).setData(LocalDate.now())
                        .setLocal("Biblioteca").setCapituloMeta(30).build());
        assertEquals("Capítulo-meta inválido", e.getMessage());
    }

    @Test
    void naoDeveMontarSemLocalNemLink() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new EncontroBuilder().setClube(clube).setData(LocalDate.now()).setCapituloMeta(1).build());
        assertEquals("Informe o local ou o link da reunião", e.getMessage());
    }

    @Test
    void naoDeveMontarSemClube() {
        assertThrows(IllegalArgumentException.class,
                () -> new EncontroBuilder().setData(LocalDate.now()).build());
    }
}
