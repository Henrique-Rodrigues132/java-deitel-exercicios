package Chapter2;//programa simples para realizar um cálculo de soma entre 2 números
import java.util.Scanner;

public class Addiction
{
    public static void main ( String[] args )
    {
        Scanner input = new Scanner (System.in);

        int number1;
        int number2;
        int sum;

        System.out.print("Enter first integer:");
        number1 = input.nextInt();

        System.out.print("Coloca o segundo dígito nessa porra:");
        number2 = input.nextInt();

        sum = number1 + number2;
        System.out.printf("A soma deu:%d \n", sum);
    }

}
