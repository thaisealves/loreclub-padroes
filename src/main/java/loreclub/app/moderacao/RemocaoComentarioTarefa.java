package loreclub.app.moderacao;

import loreclub.app.clube.Discussao;
import loreclub.app.comentario.Comentario;

public class RemocaoComentarioTarefa implements Tarefa {
    private Discussao discussao;
    private Comentario comentario;
    private int posicao;

    public RemocaoComentarioTarefa(Discussao discussao, Comentario comentario) {
        this.discussao = discussao;
        this.comentario = comentario;
    }

    public void executar() {
        this.posicao = this.discussao.remover(comentario);
    }

    public void cancelar() {
        this.discussao.restaurar(posicao, comentario);
    }
}
