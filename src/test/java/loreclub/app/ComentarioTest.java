package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.comentario.Comentario;
import loreclub.app.comentario.ComentarioTexto;
import loreclub.app.comentario.ExibicaoVisitor;
import loreclub.app.comentario.NotificacaoVisitor;
import loreclub.app.leitura.MundoAberto;
import loreclub.app.moderacao.FechamentoDiscussaoTarefa;
import loreclub.app.obra.Obra;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Template Method + Visitor + Decorator
public class ComentarioTest {
    Usuario ana;
    Usuario bia;
    Usuario caio;
    Clube clube;

    @BeforeEach
    void setUp() {
        ana = new Usuario("Ana");
        bia = new Usuario("Bia");
        caio = new Usuario("Caio");
        clube = ana.criarClube("Clássicos", "Livro", true);
        bia.entrar(clube);
        caio.entrar(clube);
        clube.escolherObra(ana, "Dom Casmurro");
        ana.concluirCapitulo(clube, 3);
        caio.concluirCapitulo(clube, 3);
        bia.concluirCapitulo(clube, 1);
    }

    // ---------- Template Method ----------

    @Test
    void naoDeveComentarCapituloNaoConcluido() {
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> bia.comentar(clube, 3, "O que acham?", false));
        assertEquals("Conclua o capítulo 3 antes de comentar", e.getMessage());
    }

    @Test
    void naoDeveComentarComLink() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> ana.comentar(clube, 1, "olhem https://spoiler.com", false));
        assertEquals("Link não é permitido em comentário", e.getMessage());
    }

    @Test
    void naoDeveComentarVazio() {
        assertThrows(IllegalArgumentException.class, () -> ana.comentar(clube, 1, "  ", false));
    }

    @Test
    void naoDeveEnviarAudioMaiorQueUmMinuto() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> ana.comentarAudio(clube, 1, 61));
        assertEquals("Áudio deve ter entre 1 e 60 segundos", e.getMessage());
    }

    @Test
    void naoMembroNaoComenta() {
        assertThrows(IllegalStateException.class, () -> new Usuario("Zé").comentar(clube, 1, "oi", false));
    }

    @Test
    void naoDeveComentarEmDiscussaoFechada() {
        clube.executarTarefa(ana, new FechamentoDiscussaoTarefa(clube.getDiscussao(2)));
        assertThrows(IllegalStateException.class, () -> ana.comentar(clube, 2, "Fechou?", false));
    }

    // ---------- Visitor + regra spoiler-safe ----------

    @Test
    void quemConcluiuDeveVerOsComentarios() {
        ana.comentar(clube, 2, "Que capítulo!", false);
        ana.comentarAudio(clube, 2, 42);
        assertEquals(List.of("Ana: Que capítulo!", "Ana enviou um áudio (42s)"), clube.verComentarios(caio, 2));
    }

    @Test
    void quemNaoConcluiuDeveVerSoAQuantidade() {
        ana.comentar(clube, 2, "Que capítulo!", false);
        assertEquals(List.of("1 comentário(s) oculto(s). Conclua o capítulo 2 para ver."),
                clube.verComentarios(bia, 2));
    }

    @Test
    void notificacaoNaoDeveLevarOCorpoDoComentario() {
        ComentarioTexto c = new ComentarioTexto(ana, clube, 2, "Escobar morre!");
        assertEquals("Ana comentou no capítulo 2 do clube Clássicos", new NotificacaoVisitor().notificar(c));
    }

    // ---------- Decorator ----------

    @Test
    void deveNotificarSoQuemJaConcluiuOCapitulo() {
        String resultado = ana.comentar(clube, 2, "Que capítulo!", false);
        assertEquals("Comentário publicado. Leitores notificados: Caio", resultado);
        assertEquals("Ana comentou no capítulo 2 do clube Clássicos", caio.getUltimaNotificacao());
        assertNull(bia.getUltimaNotificacao());
    }

    @Test
    void mencaoDeveNotificarMesmoQuemNaoConcluiuSemSpoiler() {
        String resultado = ana.comentar(clube, 2, "@Bia corre ler esse!", false);
        assertEquals("Comentário publicado. Leitores notificados: Caio. Mencionados: Bia", resultado);
        assertEquals("Você foi mencionado(a): Ana comentou no capítulo 2 do clube Clássicos",
                bia.getUltimaNotificacao());
    }

    @Test
    void mencionadoQueJaLeuRecebeUmAvisoSo() {
        ana.comentar(clube, 2, "@Caio concorda?", false);
        assertEquals(1, caio.getNotificacoes().size());
    }

    @Test
    void deveCompartilharNoMundoAberto() {
        String resultado = caio.comentar(clube, 3, "Teoria: Capitu é inocente", true);
        assertTrue(resultado.endsWith("Compartilhado no mundo aberto"));
        Obra obra = clube.getEdicaoAtual().getObra();
        List<Comentario> geral = MundoAberto.getInstancia().listar(obra, 3);
        assertEquals("Caio: Teoria: Capitu é inocente", new ExibicaoVisitor().exibir(geral.get(geral.size() - 1)));
    }

    @Test
    void comentarioRecusadoNaoGeraNotificacao() {
        assertThrows(IllegalArgumentException.class, () -> ana.comentar(clube, 2, "www.x.com @Caio", false));
        assertTrue(caio.getNotificacoes().isEmpty());
    }
}
