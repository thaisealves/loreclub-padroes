package loreclub.app.obra;

public class FabricaLivro implements IFabricaAbstrata {
    @Override
    public ITipoObra criarTipoObra() {
        return new Livro();
    }

    @Override
    public BuscaObra criarBusca() {
        return new BuscaLivro();
    }
}
