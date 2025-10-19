public class Room {

    public int roomID;
    public String type;
    public double pricePerNight;
    public String state;

    public Room(int roomID, String type, double pricePerNight, String state) {
        this.roomID = roomID;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.state = state;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getRoomID() {
        return roomID;
    }

    @Override
    public String toString() {
        return "roomID: " + roomID + ", type: " + type + ", pricePerNight: " + pricePerNight + ", state: " + state;
    }

}
