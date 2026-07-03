package service;

import model.Customer;
import model.Reservation;
import model.Room;
import util.FileService;

import java.util.ArrayList;

public class BookingService {

    private ArrayList<Reservation> reservations = new ArrayList<>();
    private int bookingCounter = 1001;
    private int customerCounter = 1;
    private PaymentService paymentService = new PaymentService();
    private FileService fileService = new FileService();

    public void bookRoom(Customer customer, Room room,
                         String checkIn,
                         String checkOut) {

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!room.isAvailable()) {
            System.out.println("Room is already booked.");
            return;
        }

        room.setAvailable(false);

        Reservation reservation = new Reservation(
                bookingCounter++,
                customer,
                room,
                checkIn,
                checkOut,
                "Paid"
        );

        if (!paymentService.makePayment(room.getPrice())) {
            System.out.println("Booking cancelled.");
            return;
        }

        reservations.add(reservation);
        fileService.saveBooking(reservation.toString());
        
        System.out.println("\nRoom booked successfully!");
        reservation.displayReservation();
    }

    public void viewBookings() {

        if (reservations.isEmpty()) {
            System.out.println("\nNo bookings found.");
            return;
        }

        System.out.println("\n===== ALL BOOKINGS =====");

        for (Reservation reservation : reservations) {
            reservation.displayReservation();
            System.out.println();
        }
    }

    public void cancelReservation(int bookingId) {

        for (int i = 0; i < reservations.size(); i++) {

            Reservation reservation = reservations.get(i);

            if (reservation.getBookingId() == bookingId) {

                reservation.getRoom().setAvailable(true);

                reservations.remove(i);

                System.out.println("Reservation cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found.");
    }

    public int getNextCustomerId() {
        return customerCounter++;
    }
}