import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BookingManagement {

    private List<Booking> bookings;
    private List<Customer> customers;
    private List<Room> rooms;
    private List<Payment> payments;

    public BookingManagement() {
        this.bookings = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rooms = new ArrayList<>();
        this.payments = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("The customer " + customer.getName() + " with AFM: " + customer.getAfmID() + " has been added\n");
    }

    public void addRoom(Room room) {
        rooms.add(room);
        System.out.println("The room " + room.getRoomID() + " has been added\n");
    }

    public void addBooking(Booking booking) {
        for(Room room : rooms) {
            //System.out.println("Room " + room.getRoomID() + " state = " + room.getState() + "\n");
            if(room.getState().equals("Available")) {
                //System.out.println("The available room is the " + room.getRoomID() + "\n");
                bookings.add(booking);
                room.setState("Booked");
                System.out.println("\nThe booking " + booking.getBookingID() + " has been added from the " + booking.getAfmID().getName() + "\n");
                return;
            }
        }
        System.out.println("There is not available room at the moment\n");
    }

    public void removeBooking(Booking booking) {
        for(Room room : rooms) {
            //System.out.println("Room " + room.getRoomID() + " state = " + room.getState() + "\n");
            if(room.getState().equals("Booked")) {
                bookings.remove(booking);
                room.setState("Available");
                System.out.println("\nThe booking " + booking.getBookingID() + " has been removed\n");
                return;
            }
        }
        System.out.println("There is not booked room at the moment\n");
    }

    public void updatePayment(int bookingID, String paymentMethod) {

        Booking bookingToUpdate = null;

        for(Booking booking : bookings) {
            if(booking.getBookingID() == bookingID) {
                bookingToUpdate = booking;
                break;
            }
        }

        if(bookingToUpdate == null) {
            System.out.println("Booking with ID " + bookingID + "not found.\n");
        }

        // Calculating amount from the room
        double amount = bookingToUpdate.getRoomID().pricePerNight;

        // Checking if there is already payment for this booking
        Payment existingPayment = null;

        for(Payment payment : payments) {
            if(payment.bookingID == bookingToUpdate) {
                existingPayment = payment;
                break;
            }
        }

        if(existingPayment != null) {
            // Update this payment
            existingPayment.setAmountBooking(amount);
            existingPayment.paymentMethod = paymentMethod;
            existingPayment.paymentDate = new Date();
            System.out.println("\nPayment for booking " + bookingID + " has been updated. Amount: " + amount + " Method: " + paymentMethod + "\n");
        }
        else { // Create new payment
            int newPaymentID = payments.size() + 1;
            Payment payment = new Payment(newPaymentID, bookingToUpdate, amount, paymentMethod, new Date());
            payments.add(payment);
            System.out.println("\nPayment for booking " + bookingID + " has been created. Amount: " + amount + " Method: " + paymentMethod + "\n");
        }


    }

    // View all available rooms
    public void viewAvailableRooms() {
        for(Room room : rooms) {
            if(room.getState().equals("Available")) {
                System.out.println("Available Rooms: " + room);
            }
        }
    }

}
