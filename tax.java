import java.util.Scanner;
public class tax {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your income:");
        int income=sc.nextInt();
        //if and else if statement
        int tax;
        if(income<=500000)
        {
            System.out.println("0% tax");
            tax=0;
            System.out.println("Your tax is:"+tax);
        }
        else if(income>500000 && income<=1000000)
        {
            System.out.println("20% tax");
            tax=(int)(income*0.2);
            System.out.println("Your tax is:"+tax);
        }
        else if(income>1000000)
        {
            System.out.println("30% tax");
            tax=(int)(income*0.3);
            System.out.println("Your tax is:"+tax);
        }
        sc.close();
    }
}
