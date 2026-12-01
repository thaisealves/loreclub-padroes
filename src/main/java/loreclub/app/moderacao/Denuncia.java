package loreclub.app.moderacao;

import loreclub.app.comentario.Comentario;
import loreclub.app.usuario.Usuario;

public class Denuncia {
    private Usuario denunciante;
    private Comentario comentario;
    private TipoDenuncia tipo;

    public Denuncia(Usuario denunciante, Comentario comentario, TipoDenuncia tipo) {
        this.denunciante = denunciante;
        this.comentario = comentario;
        this.tipo = tipo;
    }

    public Usuario getDenunciante() {
        return denunciante;
    }

    public Comentario getComentario() {
        return comentario;
    }

    public TipoDenuncia getTipo() {
        return tipo;
    }
}
