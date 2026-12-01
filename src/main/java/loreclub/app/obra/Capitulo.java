package loreclub.app.obra;

import java.util.List;

// Composite (folha)
public class Capitulo extends ItemObra {
    public Capitulo(String titulo) {
        super(titulo);
    }

    public int getTotalCapitulos() {
        return 1;
    }

    public List<Capitulo> getCapitulos() {
        return List.of(this);
    }

    public String getDescricao() {
        return "- " + this.getTitulo() + "\n";
    }
}
