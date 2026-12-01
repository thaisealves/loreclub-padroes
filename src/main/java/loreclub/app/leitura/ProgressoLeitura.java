package loreclub.app.leitura;

import loreclub.app.obra.Edicao;

import java.util.ArrayList;
import java.util.List;

// Memento (originador): cada avanço é salvo e pode ser restaurado
public class ProgressoLeitura {
    private Edicao edicao;
    private int maxCapituloConcluido;
    private List<ProgressoMemento> memento = new ArrayList<ProgressoMemento>();

    public ProgressoLeitura(Edicao edicao) {
        this.edicao = edicao;
        this.memento.add(new ProgressoMemento(0));
    }

    public Edicao getEdicao() {
        return edicao;
    }

    public int getMaxCapituloConcluido() {
        return maxCapituloConcluido;
    }

    public void concluirAte(int capitulo) {
        if (capitulo < 1 || capitulo > edicao.getTotalCapitulos()) {
            throw new IllegalArgumentException("Capítulo inexistente");
        }
        if (capitulo <= this.maxCapituloConcluido) {
            throw new IllegalArgumentException("Capítulo já concluído");
        }
        this.maxCapituloConcluido = capitulo;
        this.memento.add(new ProgressoMemento(capitulo));
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.maxCapituloConcluido = this.memento.get(indice).getMaxCapituloConcluido();
    }

    public List<ProgressoMemento> getEstados() {
        return this.memento;
    }

    // regra spoiler-safe: só vê o que já concluiu
    public boolean capituloDestravado(int capitulo) {
        return capitulo <= this.maxCapituloConcluido;
    }
}
