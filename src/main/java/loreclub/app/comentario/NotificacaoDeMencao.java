package loreclub.app.comentario;

import loreclub.app.usuario.Usuario;

import java.util.ArrayList;
import java.util.List;

// Avisa quem foi @mencionado, mesmo sem ter concluído o capítulo (o aviso não tem spoiler)
public class NotificacaoDeMencao extends PublicadorDecorator {
    public NotificacaoDeMencao(Publicador publicador) {
        super(publicador);
    }

    public String getComplemento(Comentario comentario) {
        String aviso = "Você foi mencionado(a): " + new NotificacaoVisitor().notificar(comentario);
        List<String> mencionados = new ArrayList<>();
        for (Usuario membro : comentario.getClube().getMembros()) {
            if (membro != comentario.getAutor() && comentario.menciona(membro)) {
                membro.receberNotificacao(aviso);
                mencionados.add(membro.getNome());
            }
        }
        if (mencionados.isEmpty()) {
            return "";
        }
        return "Mencionados: " + String.join(", ", mencionados);
    }
}
