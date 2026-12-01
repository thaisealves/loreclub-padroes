package loreclub.app.comentario;

import loreclub.app.clube.Clube;
import loreclub.app.usuario.Usuario;

public class ComentarioAudio extends Comentario {
    public static final int DURACAO_MAXIMA = 60;
    private int duracaoSegundos;

    public ComentarioAudio(Usuario autor, Clube clube, int capitulo, int duracaoSegundos) {
        super(autor, clube, capitulo);
        this.duracaoSegundos = duracaoSegundos;
    }

    public int getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public String getTipo() {
        return "Áudio";
    }

    protected void validarConteudo() {
        if (duracaoSegundos <= 0 || duracaoSegundos > DURACAO_MAXIMA) {
            throw new IllegalArgumentException("Áudio deve ter entre 1 e " + DURACAO_MAXIMA + " segundos");
        }
    }

    public String aceitar(ComentarioVisitor visitor) {
        return visitor.visitarAudio(this);
    }
}
