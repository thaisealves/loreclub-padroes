package loreclub.app.leitura;

// Interpreter (expressão não terminal): guarda as duas subexpressões, não os valores.
// Só na avaliação subtrai o resultado delas, então a árvore pode ser reavaliada com outro contexto
public class Subtracao implements InterpretadorExpressao {
    private InterpretadorExpressao esquerda;
    private InterpretadorExpressao direita;

    public Subtracao(InterpretadorExpressao esquerda, InterpretadorExpressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    public double interpretar(Contexto contexto) {
        return esquerda.interpretar(contexto) - direita.interpretar(contexto);
    }
}
