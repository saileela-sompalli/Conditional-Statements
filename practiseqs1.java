import java.util.Scanner;
public class practiseqs1 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num>=0)
        {
            System.out.print("Positive number");
        }
        else if(num<=0)
        {
            System.out.print("Negative number");
        }
        else
        {
            System.out.print("Not a valid day!");
        }
        sc.close();
    }
}
