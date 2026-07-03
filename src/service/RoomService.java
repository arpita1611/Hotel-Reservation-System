package service;

import model.Room;
import java.util.ArrayList;

public class RoomService {

    private ArrayList<Room> rooms = new ArrayList<>();

    // Constructor
    public RoomService() {

        rooms.add(new Room(101, "Standard", 1500, true));
        rooms.add(new Room(102, "Standard", 1500, true));

        rooms.add(new Room(201, "Deluxe", 3000, true));
        rooms.add(new Room(202, "Deluxe", 3000, false));

        rooms.add(new Room(301, "Suite", 6000, true));
    }

    public void displayAvailableRooms() {

        System.out.println("\n===== Available Rooms =====");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isAvailable()) {
                room.displayRoom();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    public Room getRoomById(int roomId) {
        for (Room room : rooms) {

            if (room.getRoomId() == roomId) {
                return room;
            }
        }
        return null;
    }
}