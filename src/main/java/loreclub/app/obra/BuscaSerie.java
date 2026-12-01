package loreclub.app.obra;

public class BuscaSerie implements BuscaObra {
    public static final int EPISODIOS_ESTIMADOS = 10;

    public Edicao buscar(String termo) {
        Obra obra = ObraFactory.getObra(termo, "TMDb", "Serie");

        // o TMDb não devolve a contagem de episódios na busca: chute inicial que o admin ajusta depois
        Agrupamento temporada = new Agrupamento("Temporada 1");
        for (int i = 1; i <= EPISODIOS_ESTIMADOS; i++) {
            temporada.adicionar(new Capitulo("Episódio " + i));
        }
        Agrupamento estrutura = new Agrupamento(obra.getTitulo());
        estrutura.adicionar(temporada);
        return new Edicao(obra, estrutura, "TMDb");
    }
}
