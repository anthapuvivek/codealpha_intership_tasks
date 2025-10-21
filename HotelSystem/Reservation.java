public class Reservation {
    String customerName;
    Room room;
    int days;
    double totalCost;

    public Reservation(String customerName, Room room, int days) {
        this.customerName = customerName;
        this.room = room;
        this.days = days;
        this.totalCost = room.price * days;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
               ", Room: " + room.type +
               ", Days: " + days +
               ", Total: ₹" + totalCost;
    }
}
