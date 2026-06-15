import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms;

    public Hotel() {
        rooms = new ArrayList<>();

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 5000));
    }

    public void showAvailableRooms() {
        System.out.println("\nAvailable Rooms:");

        boolean found = false;

        for (Room room : rooms) {
            if (!room.isBooked()) {
                System.out.println(room);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    public void showBookedRooms() {
        System.out.println("\nBooked Rooms:");

        boolean found = false;

        for (Room room : rooms) {
            if (room.isBooked()) {
                System.out.println(room);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No booked rooms.");
        }
    }

    public void bookRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {

                if (!room.isBooked()) {
                    room.bookRoom();
                    System.out.println("Room booked successfully.");
                } else {
                    System.out.println("Room is already booked.");
                }

                return;
            }
        }

        System.out.println("Room not found.");
    }

    public void cancelBooking(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {

                if (room.isBooked()) {
                    room.cancelBooking();
                    System.out.println("Booking cancelled.");
                } else {
                    System.out.println("Room is not booked.");
                }

                return;
            }
        }

        System.out.println("Room not found.");
    }
}