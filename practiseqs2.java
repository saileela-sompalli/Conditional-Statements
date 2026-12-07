import java.util.Scanner;
public class practiseqs2 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        double temp=sc.nextDouble();
        if(temp>100)
        {
            System.out.print("You have Fever");
        }
        else
        {
            System.out.print("You don't have fever");
        }
        sc.close();
    }
}
