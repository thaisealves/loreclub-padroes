package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.clube.Discussao;
import loreclub.app.comentario.Comentario;
import loreclub.app.moderacao.AberturaDiscussaoTarefa;
import loreclub.app.moderacao.Denuncia;
import loreclub.app.moderacao.FechamentoDiscussaoTarefa;
import loreclub.app.moderacao.RemocaoComentarioTarefa;
import loreclub.app.moderacao.Responsavel;
import loreclub.app.moderacao.ResponsavelAdminClube;
import loreclub.app.moderacao.TipoDenunciaForaDoTema;
import loreclub.app.moderacao.TipoDenunciaOfensa;
import loreclub.app.moderacao.TipoDenunciaSpam;
import loreclub.app.moderacao.TipoDenunciaSpoiler;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Chain of Responsibility (denúncias) + Command (ações do admin com desfazer)
public class ModeracaoTest {
    Usuario ana;
    Usuario bia;
    Clube clube;
    Comentario comentario;

    @BeforeEach
    void setUp() {
        ana = new Usuario("Ana");
        bia = new Usuario("Bia");
        clube = ana.criarClube("Clássicos", "Livro", true);
        bia.entrar(clube);
        clube.escolherObra(ana, "Dom Casmurro");
        ana.concluirCapitulo(clube, 2);
        bia.concluirCapitulo(clube, 2);
        bia.comentar(clube, 1, "Primeiro!", false);
        comentario = clube.getDiscussao(1).getComentarios().get(0);
    }

    // ---------- Chain ----------

    @Test
    void spoilerDeveIrParaAdminDoClube() {
        assertEquals("Denúncia de Spoiler encaminhada para: Admin do clube",
                ana.denunciar(comentario, TipoDenunciaSpoiler.getInstancia()));
    }

    @Test
    void foraDoTemaDeveSubirParaODono() {
        assertEquals("Denúncia de Fora do tema encaminhada para: Dono do clube",
                ana.denunciar(comentario, TipoDenunciaForaDoTema.getInstancia()));
    }

    @Test
    void ofensaDeveSubirAteAModeracao() {
        assertEquals("Denúncia de Ofensa encaminhada para: Moderação do LoreClub",
                ana.denunciar(comentario, TipoDenunciaOfensa.getInstancia()));
    }

    @Test
    void spamDeveSubirAteAModeracao() {
        assertEquals("Denúncia de Spam encaminhada para: Moderação do LoreClub",
                ana.denunciar(comentario, TipoDenunciaSpam.getInstancia()));
    }

    @Test
    void cadeiaSemSuperiorDeveFicarSemResponsavel() {
        Responsavel admin = new ResponsavelAdminClube(null);
        Denuncia d = new Denuncia(ana, comentario, TipoDenunciaSpam.getInstancia());
        assertEquals("Sem responsável", admin.tratarDenuncia(d));
    }

    @Test
    void naoMembroNaoDenuncia() {
        assertThrows(IllegalStateException.class,
                () -> new Usuario("Zé").denunciar(comentario, TipoDenunciaSpam.getInstancia()));
    }

    // ---------- Command ----------

    @Test
    void deveFecharEReabrirDiscussao() {
        Discussao discussao = clube.getDiscussao(1);
        clube.executarTarefa(ana, new FechamentoDiscussaoTarefa(discussao));
        assertFalse(discussao.isAberta());
        clube.desfazerUltimaTarefa(ana);
        assertTrue(discussao.isAberta());
    }

    @Test
    void deveRemoverComentarioEDesfazerNaMesmaPosicao() {
        ana.comentar(clube, 1, "Segundo", false);
        Discussao discussao = clube.getDiscussao(1);
        clube.executarTarefa(ana, new RemocaoComentarioTarefa(discussao, comentario));
        assertEquals(1, discussao.getComentarios().size());
        clube.desfazerUltimaTarefa(ana);
        assertSame(comentario, discussao.getComentarios().get(0));
    }

    @Test
    void desfazerDeveSeguirOrdemInversa() {
        Discussao discussao = clube.getDiscussao(1);
        clube.executarTarefa(ana, new FechamentoDiscussaoTarefa(discussao));
        clube.executarTarefa(ana, new AberturaDiscussaoTarefa(discussao));
        clube.desfazerUltimaTarefa(ana);
        assertFalse(discussao.isAberta());
        clube.desfazerUltimaTarefa(ana);
        assertTrue(discussao.isAberta());
    }

    @Test
    void soAdminExecutaTarefa() {
        assertThrows(IllegalStateException.class,
                () -> clube.executarTarefa(bia, new FechamentoDiscussaoTarefa(clube.getDiscussao(1))));
    }

    @Test
    void adminPromovidoPeloDonoPodeModerar() {
        clube.promoverAdmin(ana, bia);
        clube.executarTarefa(bia, new FechamentoDiscussaoTarefa(clube.getDiscussao(1)));
        assertFalse(clube.getDiscussao(1).isAberta());
    }
}
