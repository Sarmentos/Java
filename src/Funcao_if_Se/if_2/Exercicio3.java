package Funcao_if_Se.if_2;

import java.util.Scanner;

public class Exercicio3 {

    public static Scanner scan = new Scanner(System.in);
    public static int numero1;
    public static int numero2;
    public static int condicionalDeMaiorValor;
    public static int condicionalDeMenorValor;
    public static boolean condiconalDeIgualdade;
    public static int resultado;

    public static void main(String[] args) {
        Pergunta();
        resultadoDoprograma();
        scan.close();
    }

    private static void Pergunta() {
        System.out.print("Entre com o primeiro numero inteiro: ");
        numero1 = scan.nextInt();

        System.out.print("Entre com o segundo numero inteiro: ");
        numero2 = scan.nextInt();

        condicionalDeMaiorValor = Math.max(numero1, numero2);

        condicionalDeMenorValor = Math.min(numero1, numero2);

        condiconalDeIgualdade = numero1 == numero2;

        if (condiconalDeIgualdade){
            resultado = 3;
        }else if (numero1 > numero2){
            resultado = 1;
        }else {
            resultado = 2;
        }
    }


    private static void resultadoDoprograma(){

        switch (resultado){
            case 1:
                System.out.println("Maior valor: " + condicionalDeMaiorValor);
                break;

            case 2:
                System.out.println("Menor valor: " + condicionalDeMenorValor);
                break;

            case 3:
                System.out.println("Igual: " + condiconalDeIgualdade);
                break;

            default:
                System.out.println("Não tem valor.");
        }
    }
}
