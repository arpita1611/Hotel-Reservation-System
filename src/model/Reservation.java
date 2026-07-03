package model;

public class Reservation {

    private int bookingId;
    private Customer customer;
    private Room room;
    private String checkInDate;
    private String checkOutDate;
    private String paymentStatus;

    public Reservation(int bookingId, Customer customer, Room room,
                       String checkInDate, String checkOutDate,
                       String paymentStatus) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.paymentStatus = paymentStatus;
    }

    public void displayReservation() {

        System.out.println("\n===== Booking Details =====");
        System.out.println("Booking ID     : " + bookingId);

        System.out.println("\nCustomer Details");
        customer.displayCustomer();

        System.out.println("\nRoom Details");
        room.displayRoom();

        System.out.println("\nCheck-In Date  : " + checkInDate);
        System.out.println("Check-Out Date : " + checkOutDate);
        System.out.println("Payment Status : " + paymentStatus);
    }
    public int getBookingId() {
        return bookingId;
    }

    public Room getRoom() {
        return room;
    }
    @Override
    public String toString() {

        return bookingId + ","
                + customer.getCustomerId() + ","
                + customer.getName() + ","
                + customer.getPhone() + ","
                + room.getRoomId() + ","
                + room.getCategory() + ","
                + checkInDate + ","
                + checkOutDate + ","
                + paymentStatus;
    }
}