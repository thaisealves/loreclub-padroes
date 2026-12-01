package loreclub.app.moderacao;

public class ResponsavelAdminClube extends Responsavel {
    public ResponsavelAdminClube(Responsavel superior) {
        listaTiposDenuncia.add(TipoDenunciaSpoiler.getInstancia());
        setSuperior(superior);
    }

    @Override
    public String getCargo() {
        return "Admin do clube";
    }
}
