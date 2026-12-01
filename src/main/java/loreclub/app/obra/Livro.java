package loreclub.app.obra;

public class Livro implements ITipoObra {
    public String nomeDoItem() {
        return "livro";
    }

    public String nomeDaUnidade() {
        return "capítulo";
    }
}
