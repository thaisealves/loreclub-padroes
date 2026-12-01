package loreclub.app.leitura;

// Interpreter (expressão terminal): número fixo da fórmula. Ex.: o "2" de "capitulosLidos * 2"
public class Numero implements InterpretadorExpressao {
    private double numero;

    public Numero(double numero) {
        this.numero = numero;
    }

    public double interpretar(Contexto contexto) {
        return numero;
    }
}
