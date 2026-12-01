package loreclub.app.moderacao;

public class TipoDenunciaSpam implements TipoDenuncia {
    private static TipoDenunciaSpam instancia = new TipoDenunciaSpam();

    private TipoDenunciaSpam() {
    }

    public static TipoDenunciaSpam getInstancia() {
        return instancia;
    }

    public String getNome() {
        return "Spam";
    }
}
