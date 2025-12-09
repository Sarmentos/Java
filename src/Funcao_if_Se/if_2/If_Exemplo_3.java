package Funcao_if_Se.if_2;

import java.util.Scanner;

public class If_Exemplo_3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite a nota do aluno: ");
        double nota = scan.nextDouble();

        if (nota >= 7){
            System.out.println("Aluno aprovado!");
        } else if (nota >= 5) {
            System.out.println("Aluno em recuperação.");
        }else {
            System.out.println("Aluno reprovado.");
        }

        scan.close();
    }
}
