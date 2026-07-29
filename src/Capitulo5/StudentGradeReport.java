package Capitulo5;

import java.util.Scanner;

public class StudentGradeReport {

    private String courseName;
    private int total;
    private int gradeCounter;
    private int aCount;
    private int bCount;
    private int cCount;
    private int dCount;
    private int fCount;

    public StudentGradeReport(String nome) {
        courseName = nome;
    }

    public void setCourseName(String nome) {
        courseName = nome;
    }

    public String getCourseName() {
        return courseName;
    }

    public void displayMessage() {
        System.out.printf(
                "Seja bem-vindo(a) ao curso de:%n%s!%n%n",
                getCourseName()
        );
    }

    public void inputGrades() {

        Scanner sc = new Scanner(System.in);
        int grade;

        System.out.printf(
                "%s%n%s%n%s%n%s%n",
                "Insira notas inteiras entre 0 e 100.",
                "Digite o indicador de fim de arquivo para finalizar a entrada:",
                "No Windows, pressione <Ctrl> + Z e depois Enter.",
                "No Linux e macOS, pressione <Ctrl> + D."
        );

        while (sc.hasNext()) {

            grade = sc.nextInt();

            total += grade;
            ++gradeCounter;

            incrementaNotasAlfabetica(grade);
        }
    }

    private void incrementaNotasAlfabetica(int grade) {

        switch (grade / 10) {

            case 9:
            case 10:
                ++aCount;
                break;

            case 8:
                ++bCount;
                break;

            case 7:
                ++cCount;
                break;

            case 6:
                ++dCount;
                break;

            default:
                ++fCount;
                break;
        }
    }

    public void mostraNotas() {

        System.out.println("\nRelatório de notas:");

        if (gradeCounter > 0) {

            double average = (double) total / gradeCounter;

            System.out.printf(
                    "O total das %d notas inseridas é: %d%n",
                    gradeCounter,
                    total
            );

            System.out.printf(
                    "A média da turma é: %.2f%n",
                    average
            );

            System.out.printf(
                    "%s%n%s%d%n%s%d%n%s%d%n%s%d%n%s%d%n",
                    "Quantidade de alunos que recebeu cada nota:",
                    "A: ", aCount,
                    "B: ", bCount,
                    "C: ", cCount,
                    "D: ", dCount,
                    "F: ", fCount
            );

        } else {
            System.out.println("Nenhuma nota foi inserida.");
        }
    }
}