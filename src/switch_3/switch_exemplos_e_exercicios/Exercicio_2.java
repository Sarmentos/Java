package switch_3.switch_exemplos_e_exercicios;

import java.util.Scanner;

public class Exercicio_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Entre com o primeiro numero: ");
        int number1 = scan.nextInt();

        System.out.println("Entre com o segundo numero: ");
        int number2 = scan.nextInt();

        System.out.println("-------------------");
        System.out.println("Entre com o Operador Aritmético");
        System.out.println("+");
        System.out.println("-");
        System.out.println("*");
        System.out.println("/");
        System.out.println("Digite a opçõa");
        char opcao = scan.next().charAt(0);

        int operador;

        switch (opcao){
            case '+':
                operador = number1 + number2;
                System.out.println("Sua soma é: "+ operador);
                break;
            case '-':
                operador = number1 - number2;
                System.out.println("Sua subtração é: "+ operador);
                break;
            case '*':
                operador = number1 * number2;
                System.out.println("Sua multiplicação é: "+ operador);
                break;
            case '/':
                operador = number1 / number2;
                System.out.println("Sua divisão é: "+ operador);
                break;
            default:
                System.out.println("Opção inválida.");
        }
        scan.close();
    }
}
