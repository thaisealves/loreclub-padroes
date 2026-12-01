package loreclub.app.comentario;

// Texto de notificação: NUNCA leva o corpo do comentário (notificação não pode dar spoiler)
public class NotificacaoVisitor implements ComentarioVisitor {
    public String notificar(Comentario comentario) {
        return comentario.aceitar(this);
    }

    @Override
    public String visitarTexto(ComentarioTexto comentario) {
        return comentario.getAutor().getNome() + " comentou no " + local(comentario);
    }

    @Override
    public String visitarAudio(ComentarioAudio comentario) {
        return comentario.getAutor().getNome() + " enviou um áudio no " + local(comentario);
    }

    private String local(Comentario comentario) {
        return comentario.getClube().getTipoObra().nomeDaUnidade() + " " + comentario.getCapitulo()
                + " do clube " + comentario.getClube().getNome();
    }
}
