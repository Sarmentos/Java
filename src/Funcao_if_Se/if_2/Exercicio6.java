package Funcao_if_Se.if_2;

import java.util.Scanner;

public class Exercicio6 {
    public static Scanner scan = new Scanner(System.in);
    public static int number;
    public static void main(String[] args) {
        Entrada();
        Verificacao();
        scan.close();
    }

    private static void Verificacao() {
    if (number > 0){
        System.out.println("Maior que zero.");
    } else if (number < 0) {
        System.out.println("Menor que zero.");
    }else {
        System.out.println("Igual a zero.");
    }
    }

    private static void Entrada() {
        System.out.print("Digite um número: ");
        number = scan.nextInt();
    }
}
