import java.io.Serializable;
public class Reservation implements Serializable {

    private Customer customer;
    private Room room;
    private int days;

    public Reservation(Customer customer, Room room, int days) {
        this.customer = customer;
        this.room = room;
        this.days = days;
    }

    public double total() {
        return room.getPrice() * days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public int getDays() {
        return days;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return customer.getName() +
                " | Room " + room.getRoomId() +
                " | Days " + days +
                " | Total " + total();
    }
}