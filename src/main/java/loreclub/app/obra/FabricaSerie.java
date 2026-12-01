package loreclub.app.obra;

public class FabricaSerie implements IFabricaAbstrata {
    @Override
    public ITipoObra criarTipoObra() {
        return new Serie();
    }

    @Override
    public BuscaObra criarBusca() {
        return new BuscaSerie();
    }
}
