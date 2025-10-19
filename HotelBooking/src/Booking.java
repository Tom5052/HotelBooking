import java.util.Date;

public class Booking {

    public int bookingID;
    public Customer afmID;
    public Room roomID;
    //public Date startDate;
    //public Date endDate;

    public Booking(int bookingID,  Customer afmID, Room roomID) {
        this.bookingID = bookingID;
        this.setAfmID(afmID);
        this.setRoomID(roomID);
        //this.startDate = startDate;
        //this.endDate = endDate;
    }

    public int getBookingID() {
        return bookingID;
    }

    public Customer getAfmID() {
        return afmID;
    }

    public Room getRoomID() {
        return roomID;
    }

    public void setAfmID(Customer afmID) {
        this.afmID = afmID;
    }

    public void setRoomID(Room roomID) {
        this.roomID = roomID;
    }

    @Override
    public String toString() {
        return "bookingID: " + bookingID + ", afmID: " + getAfmID() + ", roomID: " + getRoomID();
    }


}
