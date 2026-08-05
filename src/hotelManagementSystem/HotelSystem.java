package hotelManagementSystem;

enum AVAILABILITY{
    AVAILABLE,
    BOOKED,
    OCCUPIED,
    UNDER_MAINTENANCE;
}

abstract class User {
     String name;
     String contact_number;
     String address;
     String role;

     public User(String name, String contact_number, String address, String role) {
         this.name = name;
         this.contact_number = contact_number;
         this.address = address;
         this.role = role;
     }
}

class Admin extends User{
    public Admin(String name, String contact_number, String address, String role){
        super(name, contact_number, address, role);
    }
}

public class HotelSystem {

}
