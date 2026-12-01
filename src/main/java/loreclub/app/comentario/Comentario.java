package loreclub.app.comentario;

import loreclub.app.clube.Clube;
import loreclub.app.usuario.Usuario;

// Template Method: publicar() fixa as regras do LoreClub; cada tipo valida o próprio conteúdo.
// Visitor: elemento visitado (exibição e notificação).
public abstract class Comentario {
    private Usuario autor;
    private Clube clube;
    private int capitulo;

    public Comentario(Usuario autor, Clube clube, int capitulo) {
        this.autor = autor;
        this.clube = clube;
        this.capitulo = capitulo;
    }

    public Usuario getAutor() {
        return autor;
    }

    public Clube getClube() {
        return clube;
    }

    public int getCapitulo() {
        return capitulo;
    }

    public abstract String getTipo();

    protected abstract void validarConteudo();

    public abstract String aceitar(ComentarioVisitor visitor);

    public boolean menciona(Usuario usuario) {
        return false;
    }

    public final String publicar() {
        if (autor.isBanido()) {
            throw new IllegalStateException("Conta banida não pode comentar");
        }
        if (!clube.isMembro(autor)) {
            throw new IllegalStateException("Só membros podem comentar no clube");
        }
        if (!clube.progressoDe(autor).capituloDestravado(capitulo)) {
            throw new IllegalStateException("Conclua o " + clube.getTipoObra().nomeDaUnidade()
                    + " " + capitulo + " antes de comentar");
        }
        validarConteudo();
        clube.getDiscussao(capitulo).adicionar(this);
        return getTipo() + " publicado";
    }
}
