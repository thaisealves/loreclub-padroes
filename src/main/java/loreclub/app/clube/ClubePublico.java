package loreclub.app.clube;

import loreclub.app.obra.IFabricaAbstrata;
import loreclub.app.usuario.Usuario;

public class ClubePublico extends Clube {
    public ClubePublico(String nome, IFabricaAbstrata fabrica, Usuario dono) {
        super(nome, fabrica, dono);
    }

    public boolean isPublico() {
        return true;
    }

    public String entrar(Usuario usuario) {
        verificarSeNaoEMembro(usuario);
        adicionarMembro(usuario);
        return "Você entrou no clube " + this.nome + " (" + this.tipoObra.nomeDoItem() + "). "
                + "A discussão é por " + this.tipoObra.nomeDaUnidade() + ".";
    }
}
