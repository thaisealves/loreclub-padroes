package loreclub.app.obra;

// Strategy (contexto): valida o termo e delega para a estratégia de busca
public class Buscador {
    private String termo;

    public Buscador(String termo) {
        this.termo = termo;
    }

    public Edicao buscar(BuscaObra busca) {
        if (termo == null || termo.isBlank()) {
            throw new IllegalArgumentException("Termo de busca obrigatório");
        }
        return busca.buscar(termo);
    }
}
