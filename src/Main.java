// package src;

import java.util.Scanner;

import model.*;
import service.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RoomService roomService = new RoomService();
        BookingService bookingService = new BookingService();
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
                    roomService.displayAvailableRooms();
                    break;

                case 2:
                    System.out.print("Enter Room ID: ");
                    int roomId = sc.nextInt();
                    sc.nextLine(); // consume newline

                    Room room = roomService.getRoomById(roomId);

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Check-In Date: ");
                    String checkIn = sc.nextLine();

                    System.out.print("Enter Check-Out Date: ");
                    String checkOut = sc.nextLine();

                    Customer customer = new Customer(bookingService.getNextCustomerId(),
                            name,
                            phone
                    );

                    bookingService.bookRoom(customer, room, checkIn, checkOut);

                    break;

                case 3:
                    System.out.print("Enter Booking ID: ");
                    int bookingId = sc.nextInt();

                    bookingService.cancelReservation(bookingId);

                    break;

                case 4:
                    bookingService.viewBookings();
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