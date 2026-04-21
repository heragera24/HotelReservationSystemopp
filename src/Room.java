import java.io.Serializable;

public class Room implements Serializable {
    private int roomId;
    private String type;
    private double price;
    private boolean isAvailable;

    public Room(int roomId, String type, double price) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
        this.isAvailable = true;
    }

    public int getRoomId() {
        return roomId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean status) {
        isAvailable = status;
    }

    public double getPrice() {
        return price;
    }
}