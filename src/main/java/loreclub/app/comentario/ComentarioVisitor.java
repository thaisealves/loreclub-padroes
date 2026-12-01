package loreclub.app.comentario;

// Visitor: novas operações sobre comentários sem mexer em ComentarioTexto/ComentarioAudio
public interface ComentarioVisitor {
    String visitarTexto(ComentarioTexto comentario);
    String visitarAudio(ComentarioAudio comentario);
}
