package Exemplo2.cliente;

import Exemplo2.xmlrpc.ClienteXmlRpc;

public class CalculadoraCliente {

    private ClienteXmlRpc cliente;

    public CalculadoraCliente() {

        cliente = new ClienteXmlRpc();
    }

    public double soma(double x, double y) {

        Object[] parametros = new Object[]{x, y};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.soma",
                        parametros
                );

        return resultado;
    }

    public double subtracao(double x, double y) {

        Object[] parametros = new Object[]{x, y};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.subtracao",
                        parametros
                );

        return resultado;
    }

    public double multiplicacao(double x, double y) {

        Object[] parametros = new Object[]{x, y};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.multiplicacao",
                        parametros
                );

        return resultado;
    }

    public double divisao(double x, double y) {

        Object[] parametros = new Object[]{x, y};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.divisao",
                        parametros
                );

        return resultado;
    }

    public double potencia(double x, double y) {

        Object[] parametros = new Object[]{x, y};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.potencia",
                        parametros
                );

        return resultado;
    }

    public double raiz(double x) {

        Object[] parametros = new Object[]{x};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.raiz",
                        parametros
                );

        return resultado;
    }

    public double seno(double x) {

        Object[] parametros = new Object[]{x};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.seno",
                        parametros
                );

        return resultado;
    }

    public double cosseno(double x) {

        Object[] parametros = new Object[]{x};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.cosseno",
                        parametros
                );

        return resultado;
    }

    public double tangente(double x) {

        Object[] parametros = new Object[]{x};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.tangente",
                        parametros
                );

        return resultado;
    }

    public double log(double x) {

        Object[] parametros = new Object[]{x};

        Double resultado =
                (Double) cliente.executar(
                        "Calc.log",
                        parametros
                );

        return resultado;
    }
}