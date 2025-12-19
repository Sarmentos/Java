package switch_3.switch_exemplos_e_exercicios;

import java.util.Scanner;

public class Exercicio_3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Entre com uma Letra do Alfabeto: ");
        char letraDoAlfabeto = scan.next().toLowerCase().charAt(0);

        switch (letraDoAlfabeto){
            case 'a':
                System.out.println("Você digitou A uma Vogal");
                break;
            case 'e':
                System.out.println("Você digitou E uma Vogal");
                break;
            case 'i':
                System.out.println("Você digitou I uma Vogal");
                break;
            case 'o':
                System.out.println("Você digitou O uma Vogal");
                break;
            case 'u':
                System.out.println("Você digitou U uma Vogal");
                break;
            default:
                System.out.println("Não e uma Vogal.");
        }
        scan.close();
    }
}
