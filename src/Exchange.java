import java.util.Scanner;

public class Exchange {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       
       System.out.print("Total Payment: ");
       double totalPayment = input.nextDouble();

       System.out.print("Money: ");
       double money = input.nextDouble();

       double exchange = money - totalPayment;

       System.out.println("Exchange: Rp " + exchange);
    }
    
}
