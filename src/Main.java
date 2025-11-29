import java.util.Scanner;
import java.util.stream.Stream;

public class Main
{
    static void main()
    {
        Scanner sc= new Scanner(System.in);
        System.out.print("Please enter the first number: ");
        int num1=sc.nextInt();

        System.out.print("Please enter the second number: ");
        int num2 =sc.nextInt();

        System.out.print("Please enter the third number: ");
        int num3=sc.nextInt();
        sc.close();

        Stream.iterate(num1,s->s<=num2,s->s+1).filter(s->s%num3 ==0).forEach(s->System.out.print(s+" "));

    }
}
