
import java.util.HashMap;
import java.util.Scanner;

// Custom Exception Classes
class RoomNotFoundException extends Exception {
    RoomNotFoundException(String msg) {
        super(msg);
    }
}

class DuplicateRoomException extends Exception {
    DuplicateRoomException(String msg) {
        super(msg);
    }
}

class InvalidPriceException extends Exception {
    InvalidPriceException(String msg) {
        super(msg);
    }
}

// Hotel Class
class Hotel {
    int roomId;
    String guestName;
    String roomType;
    double price;

    Hotel(int roomId, String guestName, String roomType, double price) {
        this.roomId = roomId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.price = price;
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("Room ID    : " + roomId);
        System.out.println("Guest Name : " + guestName);
        System.out.println("Room Type  : " + roomType);
        System.out.println("Price      : " + price);
    }
}

// Main Class
public class HotelManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static HashMap<Integer, Hotel> rooms = new HashMap<>();

    // Read Menu Choice
    static int readMenuChoice() {
        while (true) {
            System.out.print("Enter your choice: ");
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Read Room ID
    static int readRoomId() {
        while (true) {
            System.out.print("Enter Room ID: ");
            String input = sc.nextLine().trim();

            try {
                int id = Integer.parseInt(input);

                if (id > 0) {
                    return id;
                }

                System.out.println("Room ID must be greater than zero.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid Room ID! Enter a valid number.");
            }
        }
    }

    // Read Guest Name
    static String readText(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }

    // Select Room Type Using Number
    static String readRoomType() {
        while (true) {
            System.out.println("\nAvailable Room Types:");
            System.out.println("1. Single");
            System.out.println("2. Double");
            System.out.println("3. Deluxe");
            System.out.println("4. Suite");

            System.out.print("Select Room Type (1-4): ");
            String input = sc.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        return "Single";

                    case 2:
                        return "Double";

                    case 3:
                        return "Deluxe";

                    case 4:
                        return "Suite";

                    default:
                        System.out.println(
                            "Invalid choice! Select between 1 and 4."
                        );
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Read Room Price
    static double readPrice() throws InvalidPriceException {
        while (true) {
            System.out.print("Enter Room Price: ");
            String input = sc.nextLine().trim();

            try {
                double price = Double.parseDouble(input);

                if (Double.isFinite(price) && price > 0) {
                    return price;
                }

                System.out.println("Price must be greater than zero.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid price! Enter a valid number.");
            }
        }
    }

    // Add Booking
    static void addBooking() {
        try {
            System.out.println("\n--- Add Booking ---");

            int id = readRoomId();

            if (rooms.containsKey(id)) {
                throw new DuplicateRoomException(
                    "Room ID already exists!"
                );
            }

            String type = readRoomType();
            String name = readText("Enter Guest Name: ");
            double price = readPrice();

            Hotel h = new Hotel(id, name, type, price);

            rooms.put(id, h);

            System.out.println("Booking added successfully!");

        } catch (DuplicateRoomException | InvalidPriceException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display All Bookings
    static void displayBookings() {
        System.out.println("\n--- All Bookings ---");

        if (rooms.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        for (Hotel h : rooms.values()) {
            h.display();
        }
    }

    // Search Booking By Room ID
    static void searchBooking() {
        try {
            System.out.println("\n--- Search Booking ---");

            int id = readRoomId();

            Hotel h = rooms.get(id);

            if (h == null) {
                throw new RoomNotFoundException(
                    "Room ID not found!"
                );
            }

            h.display();

        } catch (RoomNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // Update Booking
    static void updateBooking() {
        try {
            System.out.println("\n--- Update Booking ---");

            int id = readRoomId();

            Hotel h = rooms.get(id);

            if (h == null) {
                throw new RoomNotFoundException(
                    "Room ID not found!"
                );
            }

            System.out.println("Enter New Details:");

            String type = readRoomType();
            String name = readText("Enter New Guest Name: ");
            double price = readPrice();

            h.roomType = type;
            h.guestName = name;
            h.price = price;

            System.out.println("Booking updated successfully!");

        } catch (RoomNotFoundException | InvalidPriceException e) {
            System.out.println(e.getMessage());
        }
    }

    // Delete Booking
    static void deleteBooking() {
        try {
            System.out.println("\n--- Delete Booking ---");

            int id = readRoomId();

            if (!rooms.containsKey(id)) {
                throw new RoomNotFoundException(
                    "Room ID not found!"
                );
            }

            rooms.remove(id);

            System.out.println("Booking deleted successfully!");

        } catch (RoomNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Booking");
            System.out.println("2. Display All Bookings");
            System.out.println("3. Search Booking by Room ID");
            System.out.println("4. Update Booking");
            System.out.println("5. Delete Booking");
            System.out.println("6. Exit");

            choice = readMenuChoice();

            switch (choice) {

                case 1:
                    addBooking();
                    break;

                case 2:
                    displayBookings();
                    break;

                case 3:
                    searchBooking();
                    break;

                case 4:
                    updateBooking();
                    break;

                case 5:
                    deleteBooking();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using Hotel Management System!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid option! Please select between 1 and 6."
                    );
            }

        } while (choice != 6);

        sc.close();
    }
}
