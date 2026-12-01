package loreclub.app.comentario;

import loreclub.app.clube.Clube;
import loreclub.app.usuario.Usuario;

import java.util.ArrayList;
import java.util.List;

// Avisa quem já concluiu o capítulo (quem não concluiu não pode nem saber que há conversa nova)
public class NotificacaoLeitores extends PublicadorDecorator {
    public NotificacaoLeitores(Publicador publicador) {
        super(publicador);
    }

    public String getComplemento(Comentario comentario) {
        Clube clube = comentario.getClube();
        String aviso = new NotificacaoVisitor().notificar(comentario);
        List<String> notificados = new ArrayList<>();
        for (Usuario membro : clube.getMembros()) {
            if (membro == comentario.getAutor() || comentario.menciona(membro)) {
                continue; // menção tem aviso próprio, sem duplicar
            }
            if (clube.progressoDe(membro).capituloDestravado(comentario.getCapitulo())) {
                membro.receberNotificacao(aviso);
                notificados.add(membro.getNome());
            }
        }
        if (notificados.isEmpty()) {
            return "";
        }
        return "Leitores notificados: " + String.join(", ", notificados);
    }
}
