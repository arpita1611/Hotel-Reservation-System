package service;

import java.util.Scanner;

public class PaymentService {

    public boolean makePayment(double amount) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== PAYMENT =====");
        System.out.println("Amount: ₹" + amount);

        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.println("3. Cash");

        System.out.print("Choose payment method: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Payment via UPI successful.");
                break;

            case 2:
                System.out.println("Payment via Card successful.");
                break;

            case 3:
                System.out.println("Payment will be collected at the hotel.");
                break;

            default:
                System.out.println("Invalid payment method.");
                return false;
        }

        return true;
    }
}