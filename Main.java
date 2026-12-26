import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
double balance = 2500.75;
        Scanner input = new Scanner(System.in);

   int pin = 1234;
   int t = 0;
   while(t < 3){

       System.out.println("Enter the Pin");
       int n = input.nextInt();
       if(n == pin){
           break;
       }
       else {
           System.out.println("wrong try again");

           t ++;
           continue;
       }
   }
        if ( t == 3){
            System.out.println("'Your account has been locked.'");
            return;

        }
  /*      int choice;
        do {
System.out.println("1. Check Balance");
System.out.println("2. Deposit");
System.out.println("3. Withdraw");
System.out.println("4. Show Account Status");
System.out.println("5. Exit");
System.out.println("===================================");

           choice = input.nextInt();
        } while ( choice != 5);
        if (choice>=6){
            System.out.println("wrong choice");
        }*/
        int choice;
do {
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Show Account Status");
        System.out.println("5. Exit");
        System.out.println("===================================");
    choice = input.nextInt();
        switch (choice){
            case 1 :
                System.out.println("your balance is  " + balance);
                break;
            case 2:
                double deposit = input.nextDouble();
                if (deposit > 0 ){
                    balance = balance + deposit;
                    System.out.println("your blnce is  " + balance);
                }
                else {
                    System.out.println("not invalid");
                }
                break ;
            case 3:
                System.out.println("Enter the num to with draw " );
                double draw = input.nextDouble();
                if (draw < balance && draw > 0){
                    balance -= draw ;
                }
                else {
                    System.out.println("Insufficient balance. " );
                }
               break;
            case 4:
                if (balance >= 5000) {
                    System.out.println("VIP Customer");
                }
                else if (balance >= 1000) {
                    System.out.println("Regular Customer");
                }
                else {
                    System.out.println("Low Balance");
                }
break;
            case 5:
                System.out.println("'Thank you for using our ATM.");
break;
            default:
                System.out.println("Invalid choice");
        }
    } while (choice != 5);
}
}
