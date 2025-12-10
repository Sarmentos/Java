package Funcao_if_Se.if_2;

import java.util.Scanner;

public class Exercicio5 {
    public static Scanner scan = new Scanner(System.in);
    public static int number;
    public static boolean multiplo = number % 3 == 0 && number % 5 == 0;
    public static void main(String[] args) {
        Entrada();
        Resultado();
        scan.close();
    }

    private static void Entrada() {
        System.out.print("Entre com um numero inteiro: ");
        number = scan.nextInt();
    }

    private  static void Resultado(){
        if (multiplo){
            System.out.println("Multiplos de 3 é 5");
        }else {
            System.out.println("Não e multiplo");
        }
    }
}
