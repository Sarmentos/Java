package Funcao_if_Se.if_2;

import java.util.Scanner;

public class Exercicio4 {
        public static Scanner scan = new Scanner(System.in);
        public static int numero;
    public static void main(String[] args) {
        Entrada();
        VerificarNumero();
        scan.close();
    }

    private static void Entrada(){
        System.out.print("Entre com um número inteiro: ");
        numero = scan.nextInt();
    }

    private static void VerificarNumero() {
        if (numero >= 10 && numero <= 100){
            System.out.println("Numero dentro do intervalo.");
        }else {
            System.out.println("numero fora do intervalo.");
        }
    }
}
