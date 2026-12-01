package loreclub.app.leitura;

// Interpreter (expressão não terminal): guarda as duas subexpressões, não os valores.
// Só na avaliação multiplica o resultado delas, então a árvore pode ser reavaliada com outro contexto
public class Multiplicacao implements InterpretadorExpressao {
    private InterpretadorExpressao esquerda;
    private InterpretadorExpressao direita;

    public Multiplicacao(InterpretadorExpressao esquerda, InterpretadorExpressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    public double interpretar(Contexto contexto) {
        return esquerda.interpretar(contexto) * direita.interpretar(contexto);
    }
}
