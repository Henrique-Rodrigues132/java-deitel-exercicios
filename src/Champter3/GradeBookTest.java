package Champter3;

import java.util.Scanner;

public class GradeBookTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Insira o nome do seu curso:");
        String cursoAluno = input.nextLine();

        System.out.println("Insira o nome do professor:");
        String professor = input.nextLine();

        GradeBook livroSabedoria =
                new GradeBook(cursoAluno, professor);

        System.out.println();

        livroSabedoria.mensagemTela(cursoAluno);
        livroSabedoria.ClassAvarage();

        input.close();
    }
}