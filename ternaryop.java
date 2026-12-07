import java.util.Scanner;
public class ternaryop {
   public static void main(String args[])
   {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a number:");
    int num=sc.nextInt();
    //ternary operator
    String result=(num%2==0)?"The number is even":"The number is odd";
    System.out.println(result);
    int age=sc.nextInt();
    String result1=(age<=18 && age>=15)?"You are a minor":(age>=18 && age<30)?"You are a youth":"You are an adult";
    System.out.println(result1);
    sc.close();
   } 
}
