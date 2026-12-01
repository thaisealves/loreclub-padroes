package loreclub.app.moderacao;

import java.util.ArrayList;
import java.util.List;

// Command (invocador): executa e guarda o histórico para desfazer
public class PainelAdmin {
    private List<Tarefa> tarefas = new ArrayList<Tarefa>();

    public void executarTarefa(Tarefa tarefa) {
        this.tarefas.add(tarefa);
        tarefa.executar();
    }

    public void cancelarUltimaTarefa() {
        if (tarefas.size() != 0) {
            Tarefa tarefa = this.tarefas.get(this.tarefas.size() - 1);
            tarefa.cancelar();
            this.tarefas.remove(this.tarefas.size() - 1);
        }
    }

    public List<Tarefa> getTarefas() {
        return tarefas;
    }
}
