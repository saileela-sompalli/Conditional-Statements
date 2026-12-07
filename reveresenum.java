import java.util.Scanner;
public class reveresenum {
    //This code is to reverse the number from user
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int rev=0;
        while(num>0)
        {
            int ld=num%10;//To find the last digit
            rev=(rev*10)+ld;//To rev the number
            num=num/10;//To remove the last digit number
        }
        System.out.print(rev);
        sc.close();
    }
}
