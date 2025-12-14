package Funcao_if_Se.if_2;

import java.util.Scanner;

public class Exercicio7 {
    public static Scanner scan = new Scanner(System.in);
    public static int ano;
    public static void main(String[] args) {
        Entrada();
        Bissexto();
        scan.close();
    }

    private static void Bissexto() {
        if ( (ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0){
            System.out.println("O ano é bissexto.");
        }else {
            System.out.println("O ano não é bissexto.");
        }

    }

    private static void Entrada() {
        System.out.print("Entre com o ano: ");
        ano = scan.nextInt();
    }
}
