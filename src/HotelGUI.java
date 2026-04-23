import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

    class MainGUI extends JFrame {

    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Reservation> reservations = FileManager.load();

    private DefaultTableModel model;
    private JTable table;

    private JTextField nameField = new JTextField();
    private JTextField emailField = new JTextField();
    private JTextField roomIdField = new JTextField();
    private JTextField daysField = new JTextField();

    public MainGUI() {

        // ROOMS
        rooms.add(new Room(101, "Single", 50));
        rooms.add(new Room(102, "Double", 80));
        rooms.add(new Room(103, "Suite", 120));

        setTitle("Hotel System");
        setSize(900, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // TABLE
        model = new DefaultTableModel(new String[]{
                "Name", "Room", "Days", "Total"
        }, 0);

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // FORM
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));

        form.add(new JLabel("Name"));
        form.add(nameField);

        form.add(new JLabel("Email"));
        form.add(emailField);

        form.add(new JLabel("Room ID"));
        form.add(roomIdField);

        form.add(new JLabel("Days"));
        form.add(daysField);

        add(form, BorderLayout.NORTH);

        // BUTTONS
        JPanel buttons = new JPanel();

        JButton bookBtn = new JButton("Book");
        JButton cancelBtn = new JButton("Cancel");
        JButton updateBtn = new JButton("Update Days");
        JButton refreshBtn = new JButton("Refresh");

        buttons.add(bookBtn);
        buttons.add(cancelBtn);
        buttons.add(updateBtn);
        buttons.add(refreshBtn);

        add(buttons, BorderLayout.SOUTH);

        // ACTIONS
        bookBtn.addActionListener(e -> book());
        cancelBtn.addActionListener(e -> cancel());
        updateBtn.addActionListener(e -> update());
        refreshBtn.addActionListener(e -> refreshTable());

        refreshTable();
    }

    // ---------------- BOOK ----------------
    private void book() {

        try {
            String name = nameField.getText();
            String email = emailField.getText();
            int roomId = Integer.parseInt(roomIdField.getText());
            int days = Integer.parseInt(daysField.getText());

            if (!email.contains("@")) {
                JOptionPane.showMessageDialog(this, "Invalid email");
                return;
            }

            for (Room r : rooms) {
                if (r.getRoomId() == roomId && r.isAvailable()) {

                    Reservation res = new Reservation(
                            new Customer(name, email),
                            r,
                            days
                    );

                    reservations.add(res);
                    r.setAvailable(false);

                    FileManager.save(reservations);
                    refreshTable();

                    JOptionPane.showMessageDialog(this, "Booked!");
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Room not available");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input");
        }
    }

    // ---------------- CANCEL ----------------
    private void cancel() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select reservation");
            return;
        }

        Reservation res = reservations.get(row);

        res.getRoom().setAvailable(true);
        reservations.remove(row);

        FileManager.save(reservations);
        refreshTable();

        JOptionPane.showMessageDialog(this, "Cancelled");
    }

    // ---------------- UPDATE ----------------
    private void update() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select reservation");
            return;
        }

        try {
            int newDays = Integer.parseInt(daysField.getText());

            if (newDays <= 0) {
                JOptionPane.showMessageDialog(this, "Invalid days");
                return;
            }

            reservations.get(row).setDays(newDays);

            FileManager.save(reservations);
            refreshTable();

            JOptionPane.showMessageDialog(this, "Updated");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter days");
        }
    }

    // ---------------- TABLE ----------------
    private void refreshTable() {

        model.setRowCount(0);

        for (Reservation r : reservations) {
            model.addRow(new Object[]{
                    r.getCustomer().getName(),
                    r.getRoom().getRoomId(),
                    r.getDays(),
                    r.total()
            });
        }
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        new MainGUI().setVisible(true);
    }
}