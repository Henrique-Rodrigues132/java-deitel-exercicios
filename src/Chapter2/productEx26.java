package Chapter2;//exercicio 2.5, v1
//
import java.util.Scanner;

public class productEx26
{
    public static void main ( String[] args)
    {
        int x1,
            x2,
            x3,
            result;

        Scanner input = new Scanner(System.in);
        System.out.print("Digite o primeiro numero inteiro: ");
        x1 = input.nextInt();
        System.out.print("\nDigite o segundo numero inteiro: ");
        x2 = input.nextInt();
        System.out.print("\nDigite o terceiro numero inteiro: ");
        x3 = input.nextInt();

        result = x1 * x2 * x3;
        System.out.printf("\nThe result is: %d", result);
    }
}
