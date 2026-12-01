package loreclub.app.obra;

public class CapitulosEdicao implements ICapitulos {
    private int capitulos;

    @Override
    public int getCapitulos() {
        return this.capitulos;
    }

    @Override
    public void setCapitulos(int capitulos) {
        this.capitulos = capitulos;
    }
}
