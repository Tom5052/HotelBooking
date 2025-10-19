//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        BookingManagement management = new BookingManagement();

        Customer c1 = new Customer("123", "thomas", "6971865337", "thwmaspapageorgo@gmail.com");
        Customer c2 = new Customer("234", "John", "6971865332", "pasdw@gmail.com");
        //Customer c3 = new Customer("345", "tritos", "6971865992", "aaadw@gmail.com");

        Room r1 = new Room(1, "Single", 29.99, "Available");
        Room r2 = new Room(2, "Double", 39.99, "Booked");
        Room r3 = new Room(3, "Single", 29.99, "Available");
        Room r4 = new Room(4, "Single", 29.99, "Available");

        Booking b1 = new Booking(1, c1, r1);
        Booking b2 = new Booking(2, c2, r3);
        //Booking b3 = new Booking(3, c1, r3);

        management.addCustomer(c1);
        management.addCustomer(c2);
        //management.addCustomer(c3);

        management.addRoom(r1);
        management.addRoom(r2);
        management.addRoom(r3);
        management.addRoom(r4);

        management.viewAvailableRooms();

        management.addBooking(b1);
        management.addBooking(b2);
        //management.addBooking(b3);

        //management.removeBooking(b1);

        //management.addBooking(b2);
        //management.addBooking(b3);

        //management.removeBooking(b3);
        //management.removeBooking(b2);
        //management.removeBooking(b1);
        // management.removeBooking(b1);

        management.viewAvailableRooms();

        management.removeBooking(b1);

        management.viewAvailableRooms();

        management.updatePayment(2, "Cash");

        management.removeBooking(b2);

    }
}