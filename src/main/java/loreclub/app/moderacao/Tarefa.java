package loreclub.app.moderacao;

// Command: ação de admin que pode ser desfeita
public interface Tarefa {
    void executar();
    void cancelar();
}
