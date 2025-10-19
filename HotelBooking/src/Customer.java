public class Customer {

    public String name;
    public String afmID;
    public String telephone;
    public String email;

    public Customer(String afmID, String name, String telephone, String email) {
        this.name = name;
        this.afmID = afmID;
        this.telephone = telephone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getAfmID() {
        return afmID;
    }

}
