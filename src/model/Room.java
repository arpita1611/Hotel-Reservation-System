package model;

public class Room {

    private int roomId;
    private String category;
    private double price;
    private boolean available;

    public Room(int roomId, String category, double price, boolean available) {
        this.roomId = roomId;
        this.category = category;
        this.price = price;
        this.available = available;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayRoom() {
        System.out.println("----------------------------");
        System.out.println("Room ID   : " + roomId);
        System.out.println("Category  : " + category);
        System.out.println("Price     : ₹" + price);
        System.out.println("Available : " + (available ? "Yes" : "No"));
    }
}