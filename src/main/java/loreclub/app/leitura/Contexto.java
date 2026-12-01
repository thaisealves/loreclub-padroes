package loreclub.app.leitura;

import java.util.HashMap;
import java.util.Map;

// Interpreter (contexto): valores das variáveis no momento da avaliação.
// A mesma árvore é avaliada com um contexto diferente para cada membro.
// Ex.: Ana -> {capitulosLidos=2, comentarios=2}
public class Contexto {
    private Map<String, Double> variaveis = new HashMap<>();

    public Contexto definir(String nome, double valor) {
        variaveis.put(nome, valor);
        return this;
    }

    public double valorDe(String nome) {
        Double valor = variaveis.get(nome);
        if (valor == null) {
            throw new IllegalArgumentException("Variável desconhecida: " + nome);
        }
        return valor;
    }
}
