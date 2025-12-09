package Funcao_if_Se.if_2;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Entre com um numero: ");
        int numero = scan.nextInt();

        if (numero > 0){
            System.out.println("Positivo!");
        }else {
            System.out.println("Não é positivo");
        }

        scan.close();
    }
}
