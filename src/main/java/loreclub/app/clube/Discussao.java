package loreclub.app.clube;

import loreclub.app.comentario.Comentario;

import java.util.ArrayList;
import java.util.List;

// Discussão de um capítulo do clube (receptor dos comandos do admin)
public class Discussao {
    private int capitulo;
    private boolean aberta = true;
    private List<Comentario> comentarios = new ArrayList<>();

    public Discussao(int capitulo) {
        this.capitulo = capitulo;
    }

    public int getCapitulo() {
        return capitulo;
    }

    public boolean isAberta() {
        return aberta;
    }

    public void abrirDiscussao() {
        this.aberta = true;
    }

    public void fecharDiscussao() {
        this.aberta = false;
    }

    public List<Comentario> getComentarios() {
        return comentarios;
    }

    public void adicionar(Comentario comentario) {
        if (!aberta) {
            throw new IllegalStateException("A discussão do capítulo " + capitulo + " está fechada");
        }
        comentarios.add(comentario);
    }

    public int remover(Comentario comentario) {
        int posicao = comentarios.indexOf(comentario);
        if (posicao < 0) {
            throw new IllegalArgumentException("Comentário não está nesta discussão");
        }
        comentarios.remove(posicao);
        return posicao;
    }

    public void restaurar(int posicao, Comentario comentario) {
        comentarios.add(posicao, comentario);
    }
}
