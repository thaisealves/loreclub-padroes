package loreclub.app.leitura;

// Memento: retrato imutável do progresso num momento
public class ProgressoMemento {
    private final int maxCapituloConcluido;

    public ProgressoMemento(int maxCapituloConcluido) {
        this.maxCapituloConcluido = maxCapituloConcluido;
    }

    public int getMaxCapituloConcluido() {
        return maxCapituloConcluido;
    }
}
