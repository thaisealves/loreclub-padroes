package loreclub.app.obra;

public class BuscaLivro implements BuscaObra {
    public Edicao buscar(String termo) {
        LivroOpenLibrary livro = OpenLibraryAPI.buscar(termo);

        // a Open Library fala em páginas; o LoreClub trabalha com capítulos
        ICapitulos capitulos = new CapitulosEdicao();
        CapitulosAdapter adapter = new CapitulosAdapter(capitulos);
        adapter.setPaginas(livro.getPaginas());
        int totalCapitulos = adapter.recuperarCapitulos();

        Obra obra = ObraFactory.getObra(livro.getTitulo(), livro.getAutor(), "Livro");
        return Edicao.simples(obra, totalCapitulos, "Capítulo", "Open Library");
    }
}
