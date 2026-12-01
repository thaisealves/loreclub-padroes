package loreclub.app.obra;

public class FabricaFilme implements IFabricaAbstrata {
    @Override
    public ITipoObra criarTipoObra() {
        return new Filme();
    }

    @Override
    public BuscaObra criarBusca() {
        return new BuscaFilme();
    }
}
