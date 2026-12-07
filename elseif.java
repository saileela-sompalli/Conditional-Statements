import java.util.Scanner;
public class elseif {
    public static void main(String args[])
    {
        //else if statement
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter age: " );
        int age=sc.nextInt();
        if(age<=18 && age>=15)
        {
            System.out.println("You are a minor");
        }
        else if(age>=18 && age<30)
        {
            System.out.println("You are a youth");
        }
        else if(age>=60)
        {
            System.out.println("You are a senior citizen");
        }
        else
        {
            System.out.println("You are a child");
        }
        sc.close();
    }
}
