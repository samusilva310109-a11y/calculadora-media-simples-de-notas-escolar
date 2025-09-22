package br.senai.sp.jandira.ds1t.calculadora.model;

import java.util.Scanner;

public class Aluno {
    String nomeDoAluno;
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    double resultadoMediaNotas;
    String situacaoAluno;

    public void inserirDados(){
        System.out.println("Insira os seguintes dados: ");
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o nome do aluno(a): ");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Digite a primeira nota do aluno(a): ");
        nota1 = leitor.nextDouble();

        System.out.print("Digite a segunda nota do aluno(a): ");
        nota2 = leitor.nextDouble();

        System.out.print("Digite a terceira nota do aluno(a): ");
        nota3 = leitor.nextDouble();

        System.out.print("Digite a quarta nota do aluno(a): ");
        nota4 = leitor.nextDouble();

        leitor.close();
        System.out.println("---------------------------");
        calcularMedia();
    }

    public void calcularMedia(){
        double somaNotas = nota1 + nota2 + nota3 + nota4;
        resultadoMediaNotas = somaNotas/4.0;

        definirSituacaoAluno();
    }
    public void definirSituacaoAluno(){
        if (resultadoMediaNotas >= 5.0){
            situacaoAluno = "Aprovado(a)";
        } else if (resultadoMediaNotas < 3.0) {
            situacaoAluno = "Reprovado(a)";
        } else {
            situacaoAluno = " em Recuperação";
        }
        exibirResultado();
    }
    public void exibirResultado(){
        System.out.println("Média do aluno(a): " + resultadoMediaNotas);
        System.out.println("Resultado: O aluno(a) " + nomeDoAluno + " está " + situacaoAluno );
    }

}
