package Champter3;
import java.util.Scanner;

public class Analysys {
    public static void main (String [] args)
    {
        Scanner sc = new Scanner (System.in);
        int aprovados = 0, reprovados = 0, alunos = 1, nota;
    System.out.println("Analisador de resultados.") ;
    System.out.println("============================================");
    System.out.println("Obs: 1 para aprovado, 2 para reprovado.");
    while (alunos <= 10)
    {
    System.out.printf("\nInsira o resultado %d aluno: ", alunos);
    nota = sc.nextInt();

    if(nota == 1){
        System.out.println("Aluno aprovado!");
        aprovados ++;
    }
    else{
        System.out.println("Aluno reprovado! T-T ");
        reprovados ++;
    }
    alunos ++;

    }
    System.out.printf("O Total de alunos que passaram no teste foi: %d.\n", aprovados);
    System.out.printf("O Totald e alunos rejeitados foi: %d.\n", reprovados);

    if(aprovados >= 8)
        System.out.println("Bonus do instrutor!");



    }

}
