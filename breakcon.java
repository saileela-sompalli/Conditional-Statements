import java.util.Scanner;
public class breakcon {
    public static void main(String args[])
    {
        /*Break statement will break the case when it find teh correct answer */
        Scanner sc=new Scanner(System.in);
        String day=sc.nextLine();
        switch(day)
        {
            case "Monday":System.out.print("1st day of the week");
            break;
            case "Tuesday":System.out.print("2nd day of the week");
            break;
            case "Wednesday":System.out.print("3rd day of the week");
            break;
            case "Thurday":System.out.print("4th day of the week");
            break;
            case "Friday":System.out.print("5th day of the week");
            break;
            case "Saturday":System.out.print("6th day of the week");
            break;
            case "Sunday":System.out.print("7th day of the week");
            break;
            default:
                System.out.print("Not a valid day!");
        }
        sc.close();

    }
}
