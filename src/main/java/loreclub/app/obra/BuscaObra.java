package loreclub.app.obra;

// Strategy: cada tipo de obra é buscado numa fonte diferente
public interface BuscaObra {
    Edicao buscar(String termo);
}
