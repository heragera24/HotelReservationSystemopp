import java.io.Serializable;

public class Reservation implements Serializable {
    public Customer customer;
    public Room room;
    private int days;

    public Reservation(Customer customer, Room room, int days) {
        this.customer = customer;
        this.room = room;
        this.days = days;
    }

    public double calculateTotal() {
        return room.getPrice() * days;

    }

    public String getInfo() {
        return "Name: " + customer.getName() +
                " | Room: " + room.getRoomId() +
                " | Days: " + days +
                " | Total: " + calculateTotal();
    }

    @Override
    public String toString() {
        return getInfo();
    }
}