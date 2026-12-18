import java.util.*;
class Switchpoc
{
    public static void main(String[] args)
    {
        Scanner Sc = new Scanner(System.in);
        System.out.println("Welcome to the bank" );
        int balance = 50000;
        int deposit;
        int withdraw;
        System.out.println("please select the choice to do : 1,2,3,4,5" );
        int choice = Sc.nextInt();
        switch(choice)
        {
            case 1 ://to check balance
                System.out.println("your balance is :"+balance);
                break;

            case 2 ://to deposit
                System.out.println("please enter amount to deposit:");
                deposit = Sc.nextInt();
                balance = balance + deposit;
                System.out.println("Your updated balance is: "+balance);
                break;

            case 3 ://to withdraw
                System.out.println("please enter amount to withdraw:");
                withdraw = Sc.nextInt();
                if(balance >= withdraw && withdraw > 0)
                {
                    balance = balance - withdraw;
                }
                else
                {
                    System.out.println("insufficent balance");
                }
                System.out.println("your account balance is: "+balance);
                break;
            case 4://to greet
                System.out.println("thank you for the service!!!!" );
                break;
        
            default:
            System.out.println("invalid choice");
        }
    }
}