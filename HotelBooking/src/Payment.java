import java.util.Date;

public class Payment {

    public int paymentID;
    public Booking bookingID;
    public double amountBooking;
    public String paymentMethod;
    public Date paymentDate;

    public Payment(int paymentID, Booking bookingID, double amountBooking, String paymentMethod, Date paymentDate) {
        this.paymentID = paymentID;
        this.bookingID = bookingID;
        this.amountBooking = amountBooking;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
    }

    public double getAmountBooking() {
        return amountBooking;
    }

    public void setAmountBooking(double amountBooking) {
        this.amountBooking = amountBooking;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

}
