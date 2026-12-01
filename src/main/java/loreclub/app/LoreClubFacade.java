package loreclub.app;

import loreclub.app.clube.Clube;
import loreclub.app.clube.ClubePrivado;
import loreclub.app.clube.ClubePublico;
import loreclub.app.comentario.Comentario;
import loreclub.app.comentario.ComentarioAudio;
import loreclub.app.comentario.ComentarioTexto;
import loreclub.app.comentario.NotificacaoDeMencao;
import loreclub.app.comentario.NotificacaoLeitores;
import loreclub.app.comentario.Publicador;
import loreclub.app.comentario.PublicadorComentario;
import loreclub.app.leitura.CompartilhamentoMundoAberto;
import loreclub.app.moderacao.Denuncia;
import loreclub.app.moderacao.TipoDenuncia;
import loreclub.app.obra.IFabricaAbstrata;
import loreclub.app.obra.MetodoFabrica;
import loreclub.app.usuario.Usuario;

// Facade: escondendo fábricas, progresso,
// template de publicação, decoradores e cadeia de denúncia
public class LoreClubFacade {
    public static Clube criarClube(Usuario dono, String nome, String tipo, boolean publico) {
        verificarConta(dono);
        IFabricaAbstrata fabrica = MetodoFabrica.getInstancia().criarFabrica(tipo);
        if (publico) {
            return new ClubePublico(nome, fabrica, dono);
        }
        return new ClubePrivado(nome, fabrica, dono);
    }

    public static String entrar(Usuario usuario, Clube clube) {
        verificarConta(usuario);
        return clube.entrar(usuario);
    }

    public static void concluirCapitulo(Usuario usuario, Clube clube, int capitulo) {
        clube.progressoDe(usuario).concluirAte(capitulo);
    }

    public static String comentar(Usuario autor, Clube clube, int capitulo, String texto,
            boolean compartilharNoMundoAberto) {
        return publicar(new ComentarioTexto(autor, clube, capitulo, texto), compartilharNoMundoAberto);
    }

    public static String comentarAudio(Usuario autor, Clube clube, int capitulo, int duracaoSegundos) {
        return publicar(new ComentarioAudio(autor, clube, capitulo, duracaoSegundos), false);
    }

    private static String publicar(Comentario comentario, boolean compartilharNoMundoAberto) {
        Publicador publicador = new PublicadorComentario();
        publicador = new NotificacaoLeitores(publicador);
        publicador = new NotificacaoDeMencao(publicador);
        if (compartilharNoMundoAberto) {
            publicador = new CompartilhamentoMundoAberto(publicador);
        }
        return publicador.publicar(comentario);
    }

    public static String denunciar(Usuario denunciante, Comentario comentario, TipoDenuncia tipo) {
        verificarConta(denunciante);
        Denuncia denuncia = new Denuncia(denunciante, comentario, tipo);
        return "Denúncia de " + tipo.getNome() + " encaminhada para: "
                + comentario.getClube().receberDenuncia(denuncia);
    }

    private static void verificarConta(Usuario usuario) {
        if (usuario.isBanido()) {
            throw new IllegalStateException("Conta banida");
        }
    }
}
