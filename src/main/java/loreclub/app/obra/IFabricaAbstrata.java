package loreclub.app.obra;

// Abstract Factory: família de objetos que precisa combinar com o tipo do clube
public interface IFabricaAbstrata {
    ITipoObra criarTipoObra();
    BuscaObra criarBusca();
}
