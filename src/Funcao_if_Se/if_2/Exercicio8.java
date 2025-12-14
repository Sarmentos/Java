package Funcao_if_Se.if_2;

import java.util.Scanner;

public class Exercicio8 {
    public static Scanner scan = new Scanner(System.in);
    public static double nota, media, soma;
    public static void main(String[] args) {
        Entrada();
        Classificacao();
    }

    private static void Classificacao() {
        if (media >= 7){
            System.out.println("Aprovado");
        } else if (media >= 5 && media <= 6.9) {
            System.out.println("Recuperação");
        }else {
            System.out.println("Reprovado");
        }
    }

    private static void Entrada() {
        soma = 0;
        for (int i = 1; i <= 2; i++){
            System.out.print("Entre com a nota" + i + ": ");
            nota = scan.nextDouble();
            soma += nota;
        }

        media = soma / 2;
    }
}
