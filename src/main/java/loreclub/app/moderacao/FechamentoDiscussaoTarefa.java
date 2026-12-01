package loreclub.app.moderacao;

import loreclub.app.clube.Discussao;

public class FechamentoDiscussaoTarefa implements Tarefa {
    private Discussao discussao;

    public FechamentoDiscussaoTarefa(Discussao discussao) {
        this.discussao = discussao;
    }

    public void executar() {
        this.discussao.fecharDiscussao();
    }

    public void cancelar() {
        this.discussao.abrirDiscussao();
    }
}
