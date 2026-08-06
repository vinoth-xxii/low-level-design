package hotelManagementSystem;

import java.util.List;

enum AVAILABILITY{
    AVAILABLE,
    BOOKED,
    OCCUPIED,
    UNDER_MAINTENANCE;
}

enum ROLES{
    ADMIN,
    STAFF,
    GUEST
}

abstract class Person {
     String name;
     String contact_number;
     String address;
     ROLES role;

     public Person(String name, String contact_number, String address, ROLES role) {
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
        staffList.add(staff);
    }
}

class Laundary implements Departments{

    @Override
    public void addStaff(Staff staff) {
        staffList.add(staff);
    }
}

class FoodService implements Departments{

    @Override
    public void addStaff(Staff staff) {
        staffList.add(staff);
    }
}

class Staff extends Person {
    public Staff(String name, String contact_name, String address){
        super(name, contact_name, address, ROLES.STAFF);
    }
}

class Admin extends Person {
    public Admin(String name, String contact_number, String address){
        super(name, contact_number, address, ROLES.ADMIN);
    }

    public void addStaff(Person staff){

    }

}

class SystemManager{
    Admin person_zero = new Admin("AI Admin", "0100111001", "100010");
    Staff cook1 = new Staff("AI cook1", "000001111", "10101011");
}

public class HotelSystem {

}
