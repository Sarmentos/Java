package Funcao_if_Se.if_2;

public class If_Exemplo_2 {
    public static void main(String[] args) {

        double nota = 6.0;

        if (nota >= 7){
            System.out.println("Aluno Aprovado!");
        } else if (nota >= 5) {
            System.out.println("Aluno em re cuperação");
        }else {
            System.out.println("Aluno Reprovado");
        }
    }
}
