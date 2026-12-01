package loreclub.app.leitura;

// Interpreter (expressão abstrata): todo nó da árvore da fórmula sabe se avaliar
// recebendo o contexto (os valores das variáveis de um membro)
public interface InterpretadorExpressao {
    public double interpretar(Contexto contexto);
}
