package loreclub.app.leitura;

import java.util.Arrays;
import java.util.List;

// Interpreter (cliente/parser): lê a fórmula UMA vez e monta a árvore de expressões.
// Depois a árvore é avaliada quantas vezes for preciso, cada vez com um contexto.
//
// Gramática (* e / antes de + e -; tokens separados por espaço):
//   expressao := termo (("+" | "-") termo)*
//   termo     := fator (("*" | "/") fator)*
//   fator     := numero | variavel
//
// Ex.: "comentarios + capitulosLidos * 2" vira
//        Adicao(Variavel(comentarios), Multiplicacao(Variavel(capitulosLidos), Numero(2)))
public class InterpretadorExpressoesAritmeticas implements InterpretadorExpressao {
    private List<String> elementos;
    private int posicao = 0;
    private InterpretadorExpressao raiz;

    public InterpretadorExpressoesAritmeticas(String formula) {
        if (formula == null || formula.isBlank()) {
            throw new IllegalArgumentException("Expressão vazia");
        }
        elementos = Arrays.asList(formula.trim().split("\\s+"));
        raiz = lerExpressao();
        // sobrou elemento sem operador entre eles (ex.: "2 3")
        if (posicao != elementos.size()) {
            throw new IllegalArgumentException("Expressão inválida");
        }
    }

    // + e - têm a menor precedência: ficam mais perto da raiz da árvore
    private InterpretadorExpressao lerExpressao() {
        InterpretadorExpressao esquerda = lerTermo();
        while (proximoE("+") || proximoE("-")) {
            String operador = elementos.get(posicao++);
            InterpretadorExpressao direita = lerTermo();
            esquerda = operador.equals("+") ? new Adicao(esquerda, direita) : new Subtracao(esquerda, direita);
        }
        return esquerda;
    }

    // * e / são lidos primeiro, então viram subárvores dentro do + e do -
    private InterpretadorExpressao lerTermo() {
        InterpretadorExpressao esquerda = lerFator();
        while (proximoE("*") || proximoE("/")) {
            String operador = elementos.get(posicao++);
            InterpretadorExpressao direita = lerFator();
            esquerda = operador.equals("*") ? new Multiplicacao(esquerda, direita) : new Divisao(esquerda, direita);
        }
        return esquerda;
    }

    // folhas da árvore: número ou nome de variável
    private InterpretadorExpressao lerFator() {
        if (posicao >= elementos.size()) {
            throw new IllegalArgumentException("Expressão inválida");
        }
        String elemento = elementos.get(posicao++);
        if (elemento.matches("\\d+(\\.\\d*)?")) {
            return new Numero(Double.parseDouble(elemento));
        }
        if (elemento.matches("[a-zA-Z]+")) {
            return new Variavel(elemento);
        }
        throw new IllegalArgumentException("Expressão com elemento inválido");
    }

    private boolean proximoE(String operador) {
        return posicao < elementos.size() && elementos.get(posicao).equals(operador);
    }

    public double interpretar(Contexto contexto) {
        return raiz.interpretar(contexto);
    }

    // atalho para fórmula sem variáveis
    public double interpretar() {
        return interpretar(new Contexto());
    }
}
