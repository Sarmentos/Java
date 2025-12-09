package Funcao_if_Se.if_2;

import java.util.Scanner;

public class If_Exemplo_5 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = scan.nextInt();

        scan.nextLine();

        System.out.println("Você é estudante? (sim/não): ");
        String estudante = scan.nextLine().toLowerCase();

        if (idade < 18 || estudante.equals("sim")){
            System.out.println("Você tem direito á meia-entrada no cinema.");
        }else {
            System.out.println("Você NÃO tem direito á meia-entrada.");
        }

        scan.close();
    }
}
