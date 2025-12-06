package PrimeirosPassos.logica;

public class Operadores_aritmeticos_relacionais_e_logica {
    public static void main(String[] args) {

        mostrarOperadoresAritmeticos();

        System.out.println("-------------------------");

        mostrarOperadoresRelacionais();

        System.out.println("-------------------------");

        mostrarOperadpresLogicos();
    }

    public static void mostrarOperadoresAritmeticos(){

        int a = 10;

        int b = 3;

        System.out.println("Soma: " + (a + b));

        System.out.println("Subtração: " + (a - b));

        System.out.println("Multiplicação: " + (a * b));

        System.out.println("Divisão: " + (a / b));

        System.out.println("Resto da divisão: " + (a % b));

    }

    public  static  void mostrarOperadoresRelacionais(){
        int x = 10;

        int y = 20;

        System.out.println("X é igual a Y ? " + (x == y));

        System.out.println("X é diferente a Y ? " + (x != y));

        System.out.println("X é maior que Y ? " + (x > y));

        System.out.println("X é menor que Y ? " + (x < y));

        System.out.println("X é maior ou igual a Y ? " + (x >= y));

        System.out.println("X é menor ou igual a Y ? " + (x <= y));

    }

    public  static  void mostrarOperadpresLogicos(){
        int idade = 18;

        boolean temCarteira =  true;

        boolean podeDirigir = (idade >= 18) && temCarteira;

        boolean podeViajarSozinho = (idade >= 18) || temCarteira;

        boolean naoTemCateira = !temCarteira;

        System.out.println("Pode dirigir ? " + podeDirigir);

        System.out.println("Pode viajar sozinho ? " + podeViajarSozinho);

        System.out.println("Não tem carteira ? " + naoTemCateira);

    }
}
