import java.util.*;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = FileManager.load();

    public static void main(String[] args) {

        rooms.add(new Room(101, "Single", 50));
        rooms.add(new Room(102, "Double", 80));
        rooms.add(new Room(103, "Suite", 120));

        while (true) {

            System.out.println("\n--- HOTEL MENU ---");
            System.out.println("1. Show rooms");
            System.out.println("2. Book room");
            System.out.println("3. Show reservations");
            System.out.println("4. Cancel reservation");
            System.out.println("5. Update reservation");
            System.out.println("6. Export CSV");
            System.out.println("7. Exit");

            int choice;

            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input");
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
                default -> System.out.println("Wrong choice");
            }
        }
    }

    static void showRooms() {
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r);
            }
        }
    }

    static void bookRoom() {

        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        if (!email.contains("@")) {
            System.out.println("Bad email");
            return;
        }

        System.out.print("Room id: ");
        int id = scanner.nextInt();

        System.out.print("Days: ");
        int days = scanner.nextInt();

        if (days <= 0) {
            System.out.println("Invalid days");
            return;
        }

        for (Room r : rooms) {
            if (r.getRoomId() == id && r.isAvailable()) {

                Customer c = new Customer(name, email);
                Reservation res = new Reservation(c, r, days);

                reservations.add(res);
                r.setAvailable(false);

                FileManager.save(reservations);

                System.out.println("Booked!");
                return;
            }
        }

        System.out.println("Room not available");
    }

    static void showReservations() {
        if (reservations.isEmpty()) {
            System.out.println("Empty");
            return;
        }

        for (int i = 0; i < reservations.size(); i++) {
            System.out.println((i + 1) + ". " + reservations.get(i));
        }
    }

    static void cancelReservation() {

        showReservations();

        if (reservations.isEmpty()) return;

        System.out.print("Index: ");
        int i = scanner.nextInt() - 1;

        if (i >= 0 && i < reservations.size()) {

            Reservation r = reservations.remove(i);
            r.getRoom().setAvailable(true);

            FileManager.save(reservations);

            System.out.println("Cancelled");
        } else {
            System.out.println("Wrong index");
        }
    }

    static void updateReservation() {

        showReservations();

        if (reservations.isEmpty()) return;

        System.out.print("Index: ");
        int i = scanner.nextInt() - 1;

        if (i >= 0 && i < reservations.size()) {

            System.out.print("New days: ");
            int d = scanner.nextInt();

            if (d <= 0) {
                System.out.println("Invalid");
                return;
            }

            reservations.get(i).setDays(d);
            FileManager.save(reservations);

            System.out.println("Updated");
        } else {
            System.out.println("Wrong index");
        }
    }
}