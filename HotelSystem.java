import java.io.*;
import java.util.*;
class Room {
    int roomId;
    String category;
    double price;
    boolean isAvailable;
    Room(int roomId, String category, double price) {
        this.roomId = roomId;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }
}
class Booking {
    int bookingId;
    String customerName;
    Room room;
    Booking(int bookingId, String customerName, Room room) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
    }
}
class HotelSystem {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    static int bookingCounter = 1;
    final String FILE_NAME = "bookings.txt";
    HotelSystem() {
        loadRooms();
        loadBookings();
    }
    void loadRooms() {
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(201, "Deluxe", 3500));
        rooms.add(new Room(202, "Deluxe", 3500));
        rooms.add(new Room(301, "Suite", 6000));
    }
    void searchRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (r.isAvailable) {
                System.out.println(
                        "Room ID: " + r.roomId +
                        ", Category: " + r.category +
                        ", Price: ₹" + r.price);
            }
        }
    }
    void bookRoom() {
        searchRooms();
        System.out.print("\nEnter Room ID to book: ");
        int roomId = sc.nextInt();
        sc.nextLine();
        Room selectedRoom = null;
        for (Room r : rooms) {
            if (r.roomId == roomId && r.isAvailable) {
                selectedRoom = r;
                break;
            }
        }
        if (selectedRoom == null) {
            System.out.println("Room not available!");
            return;
        }
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        simulatePayment(selectedRoom.price);
        selectedRoom.isAvailable = false;
        Booking booking = new Booking(bookingCounter++, name, selectedRoom);
        bookings.add(booking);
        saveBooking(booking);
        System.out.println("Booking Successful! Booking ID: " + booking.bookingId);
    }
    void cancelBooking() {
        System.out.print("\nEnter Booking ID to cancel: ");
        int id = sc.nextInt();
        Booking cancelBooking = null;
        for (Booking b : bookings) {
            if (b.bookingId == id) {
                cancelBooking = b;
                break;
            }
        }
        if (cancelBooking == null) {
            System.out.println("Booking not found!");
            return;
        }
        cancelBooking.room.isAvailable = true;
        bookings.remove(cancelBooking);
        rewriteFile();
        System.out.println("Booking Cancelled Successfully.");
    }
    void viewBookings() {
        System.out.println("\nBooking Details:");
        for (Booking b : bookings) {
            System.out.println(
                    "Booking ID: " + b.bookingId +
                    ", Name: " + b.customerName +
                    ", Room: " + b.room.roomId +
                    ", Category: " + b.room.category);
        }
    }
    void simulatePayment(double amount) {
        System.out.println("\nPayment Amount: ₹" + amount);
        System.out.println("Processing payment...");
        System.out.println("Payment Successful!\n");
    }
    void saveBooking(Booking b) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(b.bookingId + "," + b.customerName + "," +
                     b.room.roomId + "," + b.room.category + "\n");
        } catch (IOException e) {
            System.out.println("File Error!");
        }
    }
    void loadBookings() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int bookingId = Integer.parseInt(data[0]);
                String name = data[1];
                int roomId = Integer.parseInt(data[2]);
                for (Room r : rooms) {
                    if (r.roomId == roomId) {
                        r.isAvailable = false;
                        bookings.add(new Booking(bookingId, name, r));
                        bookingCounter = Math.max(bookingCounter, bookingId + 1);
                    }
                }
            }
        } catch (IOException e) {
            }
    }
    void rewriteFile() {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (Booking b : bookings) {
                fw.write(b.bookingId + "," + b.customerName + "," +
                         b.room.roomId + "," + b.room.category + "\n");
            }
        } catch (IOException e) {
            System.out.println("File Error!");
        }
    }
}
public class HotelBookingSystem {
    public static void main(String[] args) {
        HotelSystem hs = new HotelSystem();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> hs.searchRooms();
                case 2 -> hs.bookRoom();
                case 3 -> hs.cancelBooking();
                case 4 -> hs.viewBookings();
                case 5 -> {
                    System.out.println("Thank you!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}