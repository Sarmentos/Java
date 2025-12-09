package Funcao_if_Se.if_2;

import java.util.Scanner;

public class If_Exemplo_4 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Digite sua idade: ");
        int idade = scan.nextInt();

        scan.nextLine();

        System.out.println("Você é brasileiro ou naturalizado ? (sim/não): ");
        String nacionalidade = scan.nextLine().toLowerCase();

        if (idade >= 16 && nacionalidade.equals("sim")){
            System.out.println("Você pode votar ! ");
        }else {
            System.out.println("Você NÃO pode votar ! ");
        }

        scan.close();
    }
}
