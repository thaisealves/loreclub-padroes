package loreclub.app.obra;

import java.util.ArrayList;
import java.util.List;

// Composite (composto): parte de um livro ou temporada de uma série
public class Agrupamento extends ItemObra {
    private List<ItemObra> itens = new ArrayList<ItemObra>();

    public Agrupamento(String titulo) {
        super(titulo);
    }

    public void adicionar(ItemObra item) {
        this.itens.add(item);
    }

    public List<ItemObra> getItens() {
        return itens;
    }

    public int getTotalCapitulos() {
        int total = 0;
        for (ItemObra item : itens) {
            total += item.getTotalCapitulos();
        }
        return total;
    }

    public List<Capitulo> getCapitulos() {
        List<Capitulo> capitulos = new ArrayList<>();
        for (ItemObra item : itens) {
            capitulos.addAll(item.getCapitulos());
        }
        return capitulos;
    }

    public String getDescricao() {
        String saida = this.getTitulo() + "\n";
        for (ItemObra item : itens) {
            saida += item.getDescricao();
        }
        return saida;
    }

    // cópia profunda: a árvore inteira é duplicada
    @Override
    public Agrupamento clone() {
        Agrupamento copia = (Agrupamento) super.clone();
        copia.itens = new ArrayList<>();
        for (ItemObra item : this.itens) {
            copia.itens.add(item.clone());
        }
        return copia;
    }
}
