package switch_3.switch_exemplos_e_exercicios;

import java.util.Scanner;

public class switch_exemplo_1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Escolha sua cor favorita: ");

        System.out.println("1 - Azul");
        System.out.println("2 - Verde");
        System.out.println("3 - Vermelho");

        System.out.print("Digite o número da opção: ");
        int opca = scan.nextInt();

        switch (opca){
            case 1:
                System.out.println("Você escolheu a cor Azul.");
                break;

            case 2:
                System.out.println("Você escolheu a cor Verde.");
                break;

            case 3:
                System.out.println("Você escolheu a cor Vermelho.");
                break;

            default:
                System.out.println("Opção inválida.");
        }
        scan.close();
    }
}
