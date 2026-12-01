package loreclub.app;

import loreclub.app.clube.ClubePrivado;
import loreclub.app.leitura.Leitura;
import loreclub.app.usuario.Usuario;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

// Facade: um clube do começo ao fim, só com as ações do usuário
public class FluxoCompletoTest {

    @Test
    void clubePrivadoDoComecoAoFim() {
        Usuario ana = new Usuario("Ana");
        Usuario bia = new Usuario("Bia");

        ClubePrivado clube = (ClubePrivado) ana.criarClube("Clássicos BR", "Livro", false);
        clube.escolherObra(ana, "Torto Arado");

        assertEquals("Pedido enviado ao clube Clássicos BR (livro). Aguarde a aprovação de um admin.",
                bia.entrar(clube));
        clube.aprovarPedido(ana, bia);
        assertEquals("Seu pedido no clube Clássicos BR está Aprovado.", bia.getUltimaNotificacao());

        ana.concluirCapitulo(clube, 2);
        ana.comentar(clube, 2, "@Bia esse capítulo é forte", false);
        assertEquals("Você foi mencionado(a): Ana comentou no capítulo 2 do clube Clássicos BR",
                bia.getUltimaNotificacao());
        assertEquals(List.of("1 comentário(s) oculto(s). Conclua o capítulo 2 para ver."),
                clube.verComentarios(bia, 2));

        bia.concluirCapitulo(clube, 2);
        assertEquals(List.of("Ana: @Bia esse capítulo é forte"), clube.verComentarios(bia, 2));
        assertEquals(List.of("1. Capítulo 1 (lido)", "2. Capítulo 2 (lido)", "3. Capítulo 3 (atual)"),
                Leitura.listarCapitulos(clube.progressoDe(bia)).subList(0, 3));

        assertEquals(List.of("1º Ana - 5.0 pts", "2º Bia - 4.0 pts"), clube.getRanking());
    }

    @Test
    void contaBanidaNaoCriaClube() {
        Usuario ze = new Usuario("Zé");
        ze.setBanido(true);
        assertThrows(IllegalStateException.class, () -> ze.criarClube("X", "Livro", true));
    }
}
