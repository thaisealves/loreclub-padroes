package loreclub.app.obra;

public class BuscaFilme implements BuscaObra {
    public Edicao buscar(String termo) {
        Obra obra = ObraFactory.getObra(termo, "TMDb", "Filme");
        // filme é discutido como um "Lore" único
        return Edicao.simples(obra, 1, "Lore", "TMDb");
    }
}
