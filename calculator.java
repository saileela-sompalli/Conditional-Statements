import java.util.Scanner;
public class calculator {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        char val=sc.next().charAt(0);
        switch(val)
        {
            case '+':System.out.print("Sum"+ (a+b));
            break;
            case '-':System.out.print("Sub"+(a-b));
            break;
            case '*':System.out.print("Mul"+(a*b));
            break;
            case '/':System.out.print("Division"+(a/b));
            break;
            case '%':System.out.print("Remainder"+(a%b));
            break;
            default:
                System.out.print("Not a valid value!");
        }
        sc.close();
    }
}
