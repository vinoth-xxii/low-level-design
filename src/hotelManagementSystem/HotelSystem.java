package hotelManagementSystem;

import java.util.List;

enum AVAILABILITY{
    AVAILABLE,
    BOOKED,
    OCCUPIED,
    UNDER_MAINTENANCE;
}

abstract class Person {
     String name;
     String contact_number;
     String address;
     String role;

     public Person(String name, String contact_number, String address, String role) {
         this.name = name;
         this.contact_number = contact_number;
         this.address = address;
         this.role = role;
     }
}

interface Departments{
    List<Staff> staffList = null;

    abstract void addStaff(Staff staff);
}

class Cleaning implements Departments{

    @Override
    public void addStaff(Staff staff) {
        staffList.
    }
}


class Staff extends Person {
    public Staff(String name, String contact_name, String address, String role){
        super(name, contact_name, address, role);
    }
}

class Admin extends Person {
    public Admin(String name, String contact_number, String address, String role){
        super(name, contact_number, address, role);
    }

    public void addStaff(Person staff){

    }

}

public class HotelSystem {

}
