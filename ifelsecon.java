import java.util.Scanner;
public class ifelsecon {
    public static void main(String args[])
    {
        //if else statement
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        //if else statement
    
        if(num%2==0)
        {
            System.out.println("The number is even");
        }
        else
        {
            System.out.println("The number is odd");
        }
        sc.close();
    }
}
