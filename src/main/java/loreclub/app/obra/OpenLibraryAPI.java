package loreclub.app.obra;

import java.util.ArrayList;
import java.util.List;

// Simula a API externa da Open Library
public class OpenLibraryAPI {
    private static List<LivroOpenLibrary> catalogo = new ArrayList<>();

    static {
        catalogo.add(new LivroOpenLibrary("Dom Casmurro", "Machado de Assis", 256));
        catalogo.add(new LivroOpenLibrary("O Hobbit", "J. R. R. Tolkien", 310));
        catalogo.add(new LivroOpenLibrary("Torto Arado", "Itamar Vieira Junior", 264));
    }

    public static LivroOpenLibrary buscar(String termo) {
        for (LivroOpenLibrary livro : catalogo) {
            if (livro.getTitulo().toLowerCase().contains(termo.toLowerCase())) {
                return livro;
            }
        }
        throw new IllegalArgumentException("Obra não encontrada na Open Library");
    }
}
