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

enum Room_category{
    Standard,
    Deluxe,
    Suite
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
    abstract void notifyTeam();
}

class Cleaning implements Departments{

    @Override
    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    @Override
    public void notifyTeam() {

    }
}

class Laundary implements Departments{

    @Override
    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    @Override
    public void notifyTeam() {

    }
}

class FoodService implements Departments{

    @Override
    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    @Override
    public void notifyTeam() {

    }
}

class Staff extends Person {
    public Staff(String name, String contact_name, String address){
        super(name, contact_name, address, ROLES.STAFF);
//        Departments foodServices = new FoodService(); //how is this feasible?, creating object every call
//        foodServices.addStaff(this);
    }

}

class Admin extends Person {
    public Admin(String name, String contact_number, String address){
        super(name, contact_number, address, ROLES.ADMIN);
    }

    public addFoors(){

    }

    public addRooms(int floor){

    }
}

class Guest extends Person {
    public Guest(String name, String contact_number, String address){
        super(name, contact_number, address, ROLES.GUEST);
    }

    public void bookRoom(){

    }

    public void checkIn(){

    }
}

class Rooms{

    Room_category category;
    String room_number;

    public Rooms(Room_category category, int room){
    }

    //Now i understand why do we use auto wire
    public void requestCleaning(){

    }
    public void laundry(){

    }
    public  void requestFood(){

    }

}


class Floors{
    int floor_number;
    List<Rooms> roomList = null;

    public void addRoom(Rooms room){ //how to restrict, so only admin can add or modify rooms
        roomList.add(room);
    }
}

class SystemManager {
    Admin person_zero = new Admin("AI Admin", "0100111001", "100010");
    Staff cook1 = new Staff("AI cook1", "000001111", "10101011");
}

public class HotelSystem {

}
