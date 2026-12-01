package loreclub.app.obra;

import java.text.Normalizer;
import java.util.HashMap;
import java.util.Map;

// Flyweight (fábrica): mesma obra = mesma instância, ignorando caixa e acento
public class ObraFactory {
    private static Map<String, Obra> obras = new HashMap<>();

    public static Obra getObra(String titulo, String autor, String tipo) {
        String chave = normalizar(titulo) + "|" + normalizar(autor) + "|" + tipo;
        Obra obra = obras.get(chave);
        if (obra == null) {
            obra = new Obra(titulo, autor, tipo);
            obras.put(chave, obra);
        }
        return obra;
    }

    public static int getTotalObras() {
        return obras.size();
    }

    private static String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .trim();
    }
}
