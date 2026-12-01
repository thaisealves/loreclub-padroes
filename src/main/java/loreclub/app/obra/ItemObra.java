package loreclub.app.obra;

import java.util.List;

// Composite (componente): capítulo/episódio ou agrupamento (parte, temporada)
public abstract class ItemObra implements Cloneable {
    private String titulo;

    public ItemObra(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public abstract int getTotalCapitulos();

    public abstract List<Capitulo> getCapitulos();

    public abstract String getDescricao();

    @Override
    public ItemObra clone() {
        try {
            return (ItemObra) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
