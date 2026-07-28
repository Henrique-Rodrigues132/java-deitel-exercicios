package Champter3;
import java.util.Scanner;

public class GradeBook {
    private String courseName;
    private String prof;

    public GradeBook(String courseName, String prof)
    {
        this.courseName = courseName;
        this.prof = prof;
    }

    public void setProf(String professor)
    {
        prof = professor;
    }
    public String getProf()
    {
        return prof;
    }

    public void setCourseName (String name)
    {
        courseName = name;
    }
    public String getCourseName()
    {
        return courseName;
    }

    public void mensagemTela( String nomeCurso )
    {
        System.out.printf("Entao meu cria seja bdem vindo ao curso de:\n%s!\nApresentado pelo Professor:%s.", getCourseName(), getProf());
    }
    public void ClassAvarage()
    {
        int qtdNotas = 0, posicao = 1, qtdOriginal = 0;
        Double Nota = 0.0, somaTotal = 0.0 ,avarage = 0.0;
        Scanner sc = new Scanner(System.in);

        System.out.print("\nVamos calcular a média da nota de um grupo de alunos, informe o total de notas/alunos que participaram da media:");
        qtdNotas = sc.nextInt();
        qtdOriginal = qtdNotas;
        while (qtdNotas > 0 && Nota != -1)
        {
            System.out.printf("\nInsira a nota do %d aluno, ou digite -1 para kitar: ",posicao);
            Nota = sc.nextDouble();
            somaTotal = somaTotal + Nota;
            qtdNotas --;
            posicao += 1;
        }
        avarage = somaTotal / qtdOriginal;
        System.out.printf("\nA media da classe eh: %.2f.", avarage);

    }
}
