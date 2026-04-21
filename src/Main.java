import java.util.*;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = FileManager.load();

    public static void main(String[] args) {

        // initial rooms
        rooms.add(new Room(101, "Single", 50));
        rooms.add(new Room(102, "Double", 80));
        rooms.add(new Room(103, "Suite", 120));

        while (true) {
            System.out.println("\n--- HOTEL MENU ---");
            System.out.println("1. Show available rooms");
            System.out.println("2. Book room");
            System.out.println("3. Show reservations");
            System.out.println("4. Cancel reservation");
            System.out.println("5. Update reservation");
            System.out.println("6. Export to CSV");
            System.out.println("7. Exit");

            int choice;

            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> showRooms();
                case 2 -> bookRoom();
                case 3 -> showReservations();
                case 4 -> cancelReservation();
                case 5 -> updateReservation();
                case 6 -> FileManager.exportToCSV(reservations);
                case 7 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- SHOW ROOMS ----------------
    static void showRooms() {
        System.out.println("\nAvailable rooms:");
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println("Room " + room.getRoomId() +
                        " | Type: " + room.getPrice());
            }
        }
    }

    // ---------------- BOOK ROOM (CREATE) ----------------
    static void bookRoom() {

        System.out.print("Enter name: ");
        String name = scanner.next();

        System.out.print("Enter email: ");
        String email = scanner.next();



        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        if (!email.contains("@")) {
            System.out.println("Invalid email!");
            return;
        }

        System.out.print("Enter room id: ");
        int id = scanner.nextInt();

        System.out.print("Enter days: ");
        int days = scanner.nextInt();



        if (days <= 0) {
            System.out.println("Days must be > 0");
            return;
        }

        for (Room room : rooms) {
            if (room.getRoomId() == id && room.isAvailable()) {

                Customer customer = new Customer(name, email);
                Reservation res = new Reservation(customer, room, days);

                reservations.add(res);
                room.setAvailable(false);

                FileManager.save(reservations);

                System.out.println("Booked successfully!");
                return;
            }
        }

        System.out.println("Room not available!");
    }

    // ---------------- SHOW RESERVATIONS (READ) ----------------
    static void showReservations() {

        if (reservations.isEmpty()) {
            System.out.println("No reservations!");
            return;
        }

        for (int i = 0; i < reservations.size(); i++) {
            System.out.println((i + 1) + ". " + reservations.get(i).getInfo());
        }
    }

    // ---------------- CANCEL (DELETE) ----------------
    static void cancelReservation() {

        showReservations();

        if (reservations.isEmpty()) return;

        System.out.print("Choose reservation number: ");
        int index = scanner.nextInt() - 1;

        if (index >= 0 && index < reservations.size()) {

            Reservation res = reservations.remove(index);
            res.room.setAvailable(true);

            FileManager.save(reservations);

            System.out.println("Cancelled successfully!");
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // ---------------- UPDATE ----------------
    static void updateReservation() {

        showReservations();

        if (reservations.isEmpty()) return;

        System.out.print("Choose reservation number: ");
        int index = scanner.nextInt() - 1;

        if (index >= 0 && index < reservations.size()) {

            System.out.print("Enter new days: ");
            int newDays = scanner.nextInt();

            if (newDays <= 0) {
                System.out.println("Invalid days!");
                return;
            }

            Reservation old = reservations.get(index);

            Reservation updated = new Reservation(
                    new Customer(old.customer.getName(), old.customer.getEmail()),
                    old.room,
                    newDays
            );

            reservations.set(index, updated);

            FileManager.save(reservations);

            System.out.println("Updated successfully!");
        } else {
            System.out.println("Invalid choice!");
        }
    }
}