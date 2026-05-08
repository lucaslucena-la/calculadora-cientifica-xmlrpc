package Exemplo2.xmlrpc;

public class Calculadora {

    public double soma(double x, double y) {
        return x + y;
    }

    public double subtracao(double x, double y) {
        return x - y;
    }

    public double multiplicacao(double x, double y) {
        return x * y;
    }

    public double divisao(double x, double y) {

        if (y == 0) {
            throw new ArithmeticException("Divisão por zero");
        }

        return x / y;
    }

    public double potencia(double x, double y) {
        return Math.pow(x, y);
    }

    public double raiz(double x) {
        return Math.sqrt(x);
    }

    public double seno(double x) {
        return Math.sin(Math.toRadians(x));
    }

    public double cosseno(double x) {
        return Math.cos(Math.toRadians(x));
    }

    public double tangente(double x) {
        return Math.tan(Math.toRadians(x));
    }

    public double log(double x) {
        return Math.log10(x);
    }
}