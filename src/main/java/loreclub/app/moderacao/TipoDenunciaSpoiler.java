package loreclub.app.moderacao;

public class TipoDenunciaSpoiler implements TipoDenuncia {
    private static TipoDenunciaSpoiler instancia = new TipoDenunciaSpoiler();

    private TipoDenunciaSpoiler() {
    }

    public static TipoDenunciaSpoiler getInstancia() {
        return instancia;
    }

    public String getNome() {
        return "Spoiler";
    }
}
