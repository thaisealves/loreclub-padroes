package loreclub.app.obra;

// Flyweight: a obra (título, autor, tipo) é compartilhada por todas as edições e clubes
public class Obra {
    private final String titulo;
    private final String autor;
    private final String tipo;

    public Obra(String titulo, String autor, String tipo) {
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getTipo() {
        return tipo;
    }
}
