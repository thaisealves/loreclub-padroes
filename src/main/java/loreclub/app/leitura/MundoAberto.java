package loreclub.app.leitura;

import loreclub.app.comentario.Comentario;
import loreclub.app.obra.Obra;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Singleton: uma única discussão geral por obra, fora de qualquer clube
public class MundoAberto {
    private static MundoAberto instancia = new MundoAberto();
    private Map<Obra, Map<Integer, List<Comentario>>> discussoes = new HashMap<>();

    private MundoAberto() {
    }

    public static MundoAberto getInstancia() {
        return instancia;
    }

    public void compartilhar(Comentario comentario) {
        Obra obra = comentario.getClube().getEdicaoAtual().getObra();
        discussoes.computeIfAbsent(obra, o -> new HashMap<>())
                .computeIfAbsent(comentario.getCapitulo(), c -> new ArrayList<>())
                .add(comentario);
    }

    public List<Comentario> listar(Obra obra, int capitulo) {
        return discussoes.getOrDefault(obra, Map.of()).getOrDefault(capitulo, List.of());
    }
}
