package Chapter2;//versao 1.0 - Dia 14/07/26 ás 23:14
//compara inteiros
import java.util.Scanner;

public class Comparison
{
    public static void main( String[] args)
    {
        Scanner input = new Scanner (System.in);

        int number1;
        int number2;

        System.out.print("Coloque o primeiro inteiro: ");
        number1 = input.nextInt();

        System.out.print("Enter second integer: ");
        number2 = input.nextInt();

        if(number1 == number2)
            System.out.printf("%d == %d\n", number1, number2);
        if( number1 != number2)
            System.out.printf("%d != %d\n", number1, number2);
        if(number1 < number2)
            System.out.printf("%d < %d\n", number1, number2);
        if(number1 > number2)
            System.out.printf("%d > %d\n", number1, number2);
        if(number1 <= number2)
            System.out.printf("%d <= %d\n", number1, number2);
        if(number1 >= number2)
            System.out.printf("%d >= %d\n", number1, number2);
    }
}
