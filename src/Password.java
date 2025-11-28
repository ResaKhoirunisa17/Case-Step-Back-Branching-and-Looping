import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String correctPassword = "admin";
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Enter Password: ");
            String pass = input.nextLine();

            if (pass.equals(correctPassword)) {
                System.out.println("Login Successful!");
                return;
            } else {
                System.out.println("Wrong Password!");
                attempts++;
            }
        }
        System.out.println("Account Locked!");
    }
}
