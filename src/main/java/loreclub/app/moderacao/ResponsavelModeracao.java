package loreclub.app.moderacao;

public class ResponsavelModeracao extends Responsavel {
    public ResponsavelModeracao(Responsavel superior) {
        listaTiposDenuncia.add(TipoDenunciaOfensa.getInstancia());
        listaTiposDenuncia.add(TipoDenunciaSpam.getInstancia());
        setSuperior(superior);
    }

    @Override
    public String getCargo() {
        return "Moderação do LoreClub";
    }
}
