package Exemplo2;

import Exemplo2.cliente.CalculadoraCliente;

public class RequisicaoCliente {

    public static void main(String[] args) {

        CalculadoraCliente x = new CalculadoraCliente();

        System.out.println(x.soma(1, 1));
        System.out.println(x.subtracao(10, 20));
        System.out.println(x.multiplicacao(5, 4));
        System.out.println(x.divisao(20, 5));
    }
}