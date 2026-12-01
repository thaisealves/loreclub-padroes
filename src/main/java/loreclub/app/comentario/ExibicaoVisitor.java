package loreclub.app.comentario;

// Mostra o comentário completo (só para quem já destravou o capítulo)
public class ExibicaoVisitor implements ComentarioVisitor {
    public String exibir(Comentario comentario) {
        return comentario.aceitar(this);
    }

    @Override
    public String visitarTexto(ComentarioTexto comentario) {
        return comentario.getAutor().getNome() + ": " + comentario.getTexto();
    }

    @Override
    public String visitarAudio(ComentarioAudio comentario) {
        return comentario.getAutor().getNome() + " enviou um áudio (" + comentario.getDuracaoSegundos() + "s)";
    }
}
