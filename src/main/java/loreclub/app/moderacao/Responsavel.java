package loreclub.app.moderacao;

import java.util.ArrayList;
import java.util.List;

// Chain of Responsibility: a denúncia sobe até quem tem alçada para aquele tipo
public abstract class Responsavel {
    protected List<TipoDenuncia> listaTiposDenuncia = new ArrayList<>();
    private Responsavel superior;

    public Responsavel getSuperior() {
        return superior;
    }

    public void setSuperior(Responsavel superior) {
        this.superior = superior;
    }

    public abstract String getCargo();

    public String tratarDenuncia(Denuncia denuncia) {
        if (listaTiposDenuncia.contains(denuncia.getTipo())) {
            return getCargo();
        } else {
            if (superior != null) {
                return superior.tratarDenuncia(denuncia);
            } else {
                return "Sem responsável";
            }
        }
    }
}
