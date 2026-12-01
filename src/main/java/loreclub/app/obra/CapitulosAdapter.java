package loreclub.app.obra;

// Adapter: converte páginas (Open Library) em capítulos (LoreClub)
public class CapitulosAdapter extends PaginasOpenLibrary {
    public static final int PAGINAS_POR_CAPITULO = 25;
    private ICapitulos capitulosEdicao;

    public CapitulosAdapter(ICapitulos capitulosEdicao) {
        this.capitulosEdicao = capitulosEdicao;
    }

    public int recuperarCapitulos() {
        int capitulos = (int) Math.ceil(this.getPaginas() / (double) PAGINAS_POR_CAPITULO);
        capitulosEdicao.setCapitulos(Math.max(1, capitulos));
        return capitulosEdicao.getCapitulos();
    }
}
