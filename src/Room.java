import java.io.Serializable;

public class Room implements Serializable {

    private int roomId;
    private String type;
    private double price;
    private boolean available;

    public Room(int roomId, String type, double price) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
        this.available = true;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean a) {
        available = a;
    }

    @Override
    public String toString() {
        return roomId + " | " + type + " | " + price;
    }
}