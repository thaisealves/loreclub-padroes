package loreclub.app.comentario;

import loreclub.app.clube.Clube;
import loreclub.app.usuario.Usuario;

import java.util.regex.Pattern;

public class ComentarioTexto extends Comentario {
    private static final Pattern LINK = Pattern.compile("(?i)(https?://|www\\.)");
    private String texto;

    public ComentarioTexto(Usuario autor, Clube clube, int capitulo, String texto) {
        super(autor, clube, capitulo);
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    public String getTipo() {
        return "Comentário";
    }

    protected void validarConteudo() {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Comentário vazio");
        }
        if (LINK.matcher(texto).find()) {
            throw new IllegalArgumentException("Link não é permitido em comentário");
        }
    }

    @Override
    public boolean menciona(Usuario usuario) {
        return texto != null && Pattern.compile("@" + Pattern.quote(usuario.getNome()) + "\\b")
                .matcher(texto).find();
    }

    public String aceitar(ComentarioVisitor visitor) {
        return visitor.visitarTexto(this);
    }
}
