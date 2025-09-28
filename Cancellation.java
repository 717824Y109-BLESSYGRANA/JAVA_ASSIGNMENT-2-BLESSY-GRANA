package unit5;
public class Cancellation {
    private String bookingId;
    private double fee;

    public Cancellation(String bookingId, double fee) {
        this.bookingId = bookingId;
        this.fee = fee;
    }

    @Override
    public String toString() {
        return "Cancellation for Booking " + bookingId + " with fee: $" + fee;
    }
}