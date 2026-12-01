package loreclub.app.moderacao;

public class TipoDenunciaOfensa implements TipoDenuncia {
    private static TipoDenunciaOfensa instancia = new TipoDenunciaOfensa();

    private TipoDenunciaOfensa() {
    }

    public static TipoDenunciaOfensa getInstancia() {
        return instancia;
    }

    public String getNome() {
        return "Ofensa";
    }
}
