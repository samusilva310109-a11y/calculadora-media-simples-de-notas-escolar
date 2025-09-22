package br.senai.sp.jandira.ds1t.calculadora;

import br.senai.sp.jandira.ds1t.calculadora.model.Calculadora;

public class CalculadoraApp {
    public static void main(String[] args) {
        System.out.println("Inicializando o sistema...");
        System.out.println("---------------------------");
        System.out.println("***CÁCULO MÉDIA ESCOLAR***");
        System.out.println("---------------------------");


        Calculadora inicializador = new Calculadora();

        inicializador.inserirDados();

    }
}
