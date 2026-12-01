package loreclub.app.comentario;

public abstract class PublicadorDecorator implements Publicador {
    private Publicador publicador;

    public PublicadorDecorator(Publicador publicador) {
        this.publicador = publicador;
    }

    public Publicador getPublicador() {
        return publicador;
    }

    public void setPublicador(Publicador publicador) {
        this.publicador = publicador;
    }

    public abstract String getComplemento(Comentario comentario);

    public String publicar(Comentario comentario) {
        String resultado = this.publicador.publicar(comentario);
        String complemento = this.getComplemento(comentario);
        if (complemento.isEmpty()) {
            return resultado;
        }
        return resultado + ". " + complemento;
    }
}
