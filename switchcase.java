import java.util.Scanner;
public class switchcase {
    public static void main(String args[])
    {
        /*Here it will print all the cases which are correct also  */
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the day:");
        int day=sc.nextInt();
        switch(day)
        {
            case 1:System.out.print("Monday");
            case 2:System.out.print("Tuesday");
            case 3:System.out.print("Wednesday");
            case 4:System.out.print("Thursday");
            case 5:System.out.print("Friday");
            case 6:System.out.print("Saturday");
            case 7:System.out.print("Sunday");
            default:
              System.out.println("Not a valid day");
        }
        sc.close();
    }
}
