package loreclub.app.leitura;

import loreclub.app.obra.Capitulo;
import loreclub.app.obra.Edicao;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Iterator (cliente): percorre os capítulos da edição sem saber se há partes/temporadas
public class Leitura {
    public static List<String> listarCapitulos(ProgressoLeitura progresso) {
        List<String> linhas = new ArrayList<>();
        int numero = 0;
        for (Capitulo capitulo : progresso.getEdicao()) {
            numero++;
            String situacao;
            if (progresso.capituloDestravado(numero)) {
                situacao = "lido";
            } else if (numero == progresso.getMaxCapituloConcluido() + 1) {
                situacao = "atual";
            } else {
                situacao = "travado";
            }
            linhas.add(numero + ". " + capitulo.getTitulo() + " (" + situacao + ")");
        }
        return linhas;
    }

    public static Integer contarTotalCapitulos(Edicao edicao) {
        int quantidade = 0;
        for (Iterator<Capitulo> c = edicao.iterator(); c.hasNext(); ) {
            quantidade++;
            c.next();
        }
        return quantidade;
    }
}
