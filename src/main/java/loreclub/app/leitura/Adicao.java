package loreclub.app.leitura;

// Interpreter (expressão não terminal): guarda as duas subexpressões, não os valores.
// Só na avaliação soma o resultado delas, então a árvore pode ser reavaliada com outro contexto
public class Adicao implements InterpretadorExpressao {
    private InterpretadorExpressao esquerda;
    private InterpretadorExpressao direita;

    public Adicao(InterpretadorExpressao esquerda, InterpretadorExpressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    public double interpretar(Contexto contexto) {
        return esquerda.interpretar(contexto) + direita.interpretar(contexto);
    }
}
