package loreclub.app.obra;

import java.util.Iterator;

// Versão/edição de uma obra.
// Prototype: editar nunca sobrescreve uma edição em uso; clona e altera a cópia.
// Iterator: percorre os capítulos em ordem de leitura sem expor partes/temporadas.
public class Edicao implements Iterable<Capitulo>, Cloneable {
    private Obra obra;
    private Agrupamento estrutura;
    private String origem;

    public Edicao(Obra obra, Agrupamento estrutura, String origem) {
        this.obra = obra;
        this.estrutura = estrutura;
        this.origem = origem;
    }

    public static Edicao simples(Obra obra, int totalCapitulos, String unidade, String origem) {
        Agrupamento estrutura = new Agrupamento(obra.getTitulo());
        for (int i = 1; i <= totalCapitulos; i++) {
            estrutura.adicionar(new Capitulo(unidade + " " + i));
        }
        return new Edicao(obra, estrutura, origem);
    }

    public Obra getObra() {
        return obra;
    }

    public Agrupamento getEstrutura() {
        return estrutura;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public int getTotalCapitulos() {
        return estrutura.getTotalCapitulos();
    }

    public Capitulo getCapitulo(int numero) {
        if (numero < 1 || numero > getTotalCapitulos()) {
            throw new IllegalArgumentException("Capítulo inexistente");
        }
        return estrutura.getCapitulos().get(numero - 1);
    }

    @Override
    public Iterator<Capitulo> iterator() {
        return estrutura.getCapitulos().iterator();
    }

    // a obra (flyweight) continua compartilhada; a estrutura de capítulos é copiada
    @Override
    public Edicao clone() {
        try {
            Edicao copia = (Edicao) super.clone();
            copia.estrutura = this.estrutura.clone();
            return copia;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
