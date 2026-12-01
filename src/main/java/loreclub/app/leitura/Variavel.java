package loreclub.app.leitura;

// Interpreter (expressão terminal): nome que só vira número na avaliação,
// buscando o valor no contexto. Ex.: "comentarios" -> 2 para a Ana
public class Variavel implements InterpretadorExpressao {
    private String nome;

    public Variavel(String nome) {
        this.nome = nome;
    }

    public double interpretar(Contexto contexto) {
        return contexto.valorDe(nome);
    }
}
