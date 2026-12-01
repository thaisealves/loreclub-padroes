package loreclub.app.leitura;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

// Avalia da esquerda para a direita (sem precedência), como no modelo da aula
public class InterpretadorExpressoesAritmeticas implements InterpretadorExpressao {
    private InterpretadorExpressao interpretadorInicial;

    public InterpretadorExpressoesAritmeticas(String contexto) {
        Stack<InterpretadorExpressao> pilhaInterpretadores = new Stack<>();
        List<String> elementos = Arrays.asList(contexto.trim().split(" "));
        Iterator<String> iterator = elementos.iterator();
        while (iterator.hasNext()) {
            String elemento = iterator.next();
            if (elemento.matches("\\d+(\\.\\d*)?")) {
                pilhaInterpretadores.push(new Numero(Double.parseDouble(elemento)));
            } else if (elemento.equals("+") || elemento.equals("-")
                    || elemento.equals("*") || elemento.equals("/")) {
                if (!iterator.hasNext() || pilhaInterpretadores.isEmpty())
                    throw new IllegalArgumentException("Expressão inválida");
                String proximo = iterator.next();
                if (!proximo.matches("\\d+(\\.\\d*)?"))
                    throw new IllegalArgumentException("Expressão com elemento inválido");
                Numero elementoEsquerda = (Numero) pilhaInterpretadores.pop();
                Numero elementoDireita = new Numero(Double.parseDouble(proximo));
                InterpretadorExpressao interpretador;
                if (elemento.equals("+")) {
                    interpretador = new Adicao(elementoEsquerda, elementoDireita);
                } else if (elemento.equals("-")) {
                    interpretador = new Subtracao(elementoEsquerda, elementoDireita);
                } else if (elemento.equals("*")) {
                    interpretador = new Multiplicacao(elementoEsquerda, elementoDireita);
                } else {
                    interpretador = new Divisao(elementoEsquerda, elementoDireita);
                }
                pilhaInterpretadores.push(new Numero(interpretador.interpretar()));
            } else {
                throw new IllegalArgumentException("Expressão com elemento inválido");
            }
        }
        if (pilhaInterpretadores.size() != 1) {
            throw new IllegalArgumentException("Expressão inválida");
        }
        interpretadorInicial = pilhaInterpretadores.pop();
    }

    public double interpretar() {
        return interpretadorInicial.interpretar();
    }
}
