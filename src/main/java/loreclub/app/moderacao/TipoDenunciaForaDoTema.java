package loreclub.app.moderacao;

public class TipoDenunciaForaDoTema implements TipoDenuncia {
    private static TipoDenunciaForaDoTema instancia = new TipoDenunciaForaDoTema();

    private TipoDenunciaForaDoTema() {
    }

    public static TipoDenunciaForaDoTema getInstancia() {
        return instancia;
    }

    public String getNome() {
        return "Fora do tema";
    }
}
