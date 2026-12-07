import java.util.Scanner;
public class ternaryopr {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        int marks=sc.nextInt();
        String ans=(age>=18)?("Adult"):("Child");
        String result=(marks>=25)?("Pass"):("Fail");
        System.out.println(ans);
        System.out.print(result);
        sc.close();
    }
}
