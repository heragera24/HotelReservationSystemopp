import java.io.*;
import java.util.*;

public class FileManager {

    public static void save(ArrayList<Reservation> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data.dat"))) {
            out.writeObject(list);
        } catch (Exception e) {
            System.out.println("Error saving!");
        }
    }

    public static ArrayList<Reservation> load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.dat"))) {
            return (ArrayList<Reservation>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void exportToCSV(ArrayList<Reservation> list) {
        try (PrintWriter writer = new PrintWriter("export.csv")) {
            for (Reservation r : list) {
                writer.println(r.getInfo());
            }
            System.out.println("Exported to CSV!");
        } catch (Exception e) {
            System.out.println("Export error!");
        }
    }
}