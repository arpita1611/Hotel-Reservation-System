package service;

import model.Customer;
import model.Reservation;
import model.Room;

import java.util.ArrayList;

public class BookingService {

    private ArrayList<Reservation> reservations = new ArrayList<>();
    private int bookingCounter = 1001;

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

        reservations.add(reservation);

        System.out.println("\nRoom booked successfully!");
        reservation.displayReservation();
    }
}