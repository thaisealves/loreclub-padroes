package loreclub.app.moderacao;

public class ResponsavelDonoClube extends Responsavel {
    public ResponsavelDonoClube(Responsavel superior) {
        listaTiposDenuncia.add(TipoDenunciaForaDoTema.getInstancia());
        setSuperior(superior);
    }

    @Override
    public String getCargo() {
        return "Dono do clube";
    }
}
