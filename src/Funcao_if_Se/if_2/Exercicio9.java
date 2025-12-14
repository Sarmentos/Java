package Funcao_if_Se.if_2;

import java.util.Scanner;

public class Exercicio9 {
    public static Scanner scan = new Scanner(System.in);
    public static char letra;
    public static void main(String[] args) {
        Entrada();
        TratamentoDeLetras();
        scan.close();
    }

    private static void Entrada() {
        System.out.print("Entre com uma letra: ");
        letra = scan.next().toLowerCase().charAt(0);
    }

    private static void TratamentoDeLetras() {
        if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){
            System.out.println("Vogal");
        }else {
            System.out.println("É uma consoante.");
        }
    }
}
