import java.util.Scanner;
public class whileloopexm {
    public static void main(String args[])
    {
        /* This program is to print the number from 1 to n using while loop */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=1;
        while(i<=n)
        {
            System.out.print(i+" ");
            i++;
        }
        sc.close();
    }
}
