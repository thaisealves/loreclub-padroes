package loreclub.app.leitura;

import loreclub.app.comentario.Comentario;
import loreclub.app.comentario.Publicador;
import loreclub.app.comentario.PublicadorDecorator;

// Copia o comentário para a discussão geral da obra (mundo aberto)
public class CompartilhamentoMundoAberto extends PublicadorDecorator {
    public CompartilhamentoMundoAberto(Publicador publicador) {
        super(publicador);
    }

    public String getComplemento(Comentario comentario) {
        MundoAberto.getInstancia().compartilhar(comentario);
        return "Compartilhado no mundo aberto";
    }
}
