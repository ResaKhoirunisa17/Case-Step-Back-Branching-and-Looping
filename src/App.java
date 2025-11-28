import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.print("Total Payment: ");
        double totalPayment = input.nextDouble();
        
        System.out.print("Money: ");
        double money = input.nextDouble();

        double discount = 0;

        if (totalPayment > 200000) {
            discount = totalPayment * 0.20;
        }else if (totalPayment > 50000) {
            discount = totalPayment * 0.10;
        }

        double finalPayment = totalPayment - discount;
        double exchange = money - finalPayment;

        System.out.println("Discount: Rp " + discount);
        System.out.println("Final Payment: " + finalPayment);
        System.out.println("Exchange: Rp " + exchange);
    }
}
