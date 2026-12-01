package loreclub.app.moderacao;

import loreclub.app.clube.Discussao;

public class AberturaDiscussaoTarefa implements Tarefa {
    private Discussao discussao;

    public AberturaDiscussaoTarefa(Discussao discussao) {
        this.discussao = discussao;
    }

    public void executar() {
        this.discussao.abrirDiscussao();
    }

    public void cancelar() {
        this.discussao.fecharDiscussao();
    }
}
