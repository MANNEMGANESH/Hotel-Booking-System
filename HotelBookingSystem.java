import java.util.Scanner;

public class HotelBookingSystem {
    static String[] rooms;
    static boolean[] booked;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rooms in the hotel: ");
        int n = sc.nextInt();

        rooms = new String[n];
        booked = new boolean[n];

        // Initialize rooms
        for (int i = 0; i < n; i++) {
            rooms[i] = "Room " + (i + 1);
            booked[i] = false; // all rooms are initially available
        }

        int choice;
        do {
            System.out.println("\n--- Hotel Booking System ---");
            System.out.println("1. Show available rooms");
            System.out.println("2. Book a room");
            System.out.println("3. Cancel booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showAvailableRooms();
                    break;
                case 2:
                    bookRoom(sc);
                    break;
                case 3:
                    cancelBooking(sc);
                    break;
                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }

    public static void showAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        boolean available = false;
        for (int i = 0; i < rooms.length; i++) {
            if (!booked[i]) {
                System.out.println(rooms[i]);
                available = true;
            }
        }
        if (!available) {
            System.out.println("No rooms available!");
        }
    }

    public static void bookRoom(Scanner sc) {
        System.out.print("Enter room number to book: ");
        int roomNumber = sc.nextInt();

        if (roomNumber <= 0 || roomNumber > rooms.length) {
            System.out.println("Invalid room number!");
        } else if (booked[roomNumber - 1]) {
            System.out.println("Sorry, this room is already booked!");
        } else {
            booked[roomNumber - 1] = true;
            System.out.println("Room " + roomNumber + " successfully booked!");
        }
    }

    public static void cancelBooking(Scanner sc) {
        System.out.print("Enter room number to cancel booking: ");
        int roomNumber = sc.nextInt();

        if (roomNumber <= 0 || roomNumber > rooms.length) {
            System.out.println("Invalid room number!");
        } else if (!booked[roomNumber - 1]) {
            System.out.println("This room is not booked yet!");
        } else {
            booked[roomNumber - 1] = false;
            System.out.println("Booking for Room " + roomNumber + " cancelled!");
        }
    }
}
