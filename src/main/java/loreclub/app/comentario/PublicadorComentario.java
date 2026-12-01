package loreclub.app.comentario;

// Decorator (componente concreto): só publica na discussão do capítulo
public class PublicadorComentario implements Publicador {
    public String publicar(Comentario comentario) {
        return comentario.publicar();
    }
}
