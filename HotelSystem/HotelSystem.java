import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class HotelSystem {
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initializeRooms();
        int choice;
        do {
            System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View All Reservations");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> viewRooms();
                case 2 -> bookRoom();
                case 3 -> cancelReservation();
                case 4 -> viewReservations();
                case 5 -> saveToFile();
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    static void initializeRooms() {
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Deluxe", 3500));
        rooms.add(new Room(103, "Suite", 5000));
        rooms.add(new Room(104, "Standard", 2000));
        rooms.add(new Room(105, "Suite", 5000));
    }

    static void viewRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (!r.isBooked)
                System.out.println("Room " + r.roomNumber + " (" + r.type + ") - ₹" + r.price + "/night");
        }
    }

    static void bookRoom() {
        sc.nextLine(); // consume newline
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter room number to book: ");
        int num = sc.nextInt();

        Room room = null;
        for (Room r : rooms) {
            if (r.roomNumber == num && !r.isBooked) {
                room = r;
                break;
            }
        }

        if (room == null) {
            System.out.println("Room not available!");
            return;
        }

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        // Payment simulation
        double total = room.price * days;
        System.out.println("Total amount to pay: ₹" + total);
        System.out.print("Proceed to pay? (yes/no): ");
        sc.nextLine();
        String pay = sc.nextLine();

        if (pay.equalsIgnoreCase("yes")) {
            room.isBooked = true;
            Reservation res = new Reservation(name, room, days);
            reservations.add(res);
            System.out.println("✅ Booking successful!");
        } else {
            System.out.println("❌ Payment cancelled.");
        }
    }

    static void cancelReservation() {
        sc.nextLine();
        System.out.print("Enter your name to cancel booking: ");
        String name = sc.nextLine();

        Reservation found = null;
        for (Reservation r : reservations) {
            if (r.customerName.equalsIgnoreCase(name)) {
                found = r;
                break;
            }
        }

        if (found != null) {
            found.room.isBooked = false;
            reservations.remove(found);
            System.out.println("✅ Reservation cancelled.");
        } else {
            System.out.println("No reservation found for this name.");
        }
    }

    static void viewReservations() {
        System.out.println("\n=== All Reservations ===");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    static void saveToFile() {
        try (FileWriter fw = new FileWriter("reservations.txt")) {
            for (Reservation r : reservations) {
                fw.write(r.toString() + "\n");
            }
            System.out.println("💾 Data saved to reservations.txt");
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }
}
