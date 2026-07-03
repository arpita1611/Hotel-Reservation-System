// package src;

import java.util.Scanner;

import model.Room;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Searching available rooms...");

                    Room room2 = new Room(102, "Deluxe", 3000, false);
                    room2.displayRoom();
                    break;


                case 2:
                    System.out.println("Booking a room...");
                    break;

                case 3:
                    System.out.println("Cancelling reservation...");
                    break;

                case 4:
                    System.out.println("Displaying booking details...");
                    break;

                case 5:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}