import java.util.Scanner;
    public class practiseqs6 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        while(n>0)
        {
            if(n%10==0)
            {
                continue;
            }
                System.out.print(n);
                n=n/10;
        }
        sc.close();
    }

}
