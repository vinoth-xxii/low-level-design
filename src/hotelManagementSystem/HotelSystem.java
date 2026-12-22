import java.util.HashMap;
import java.util.Map;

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

class Admin extends Person {
    public Admin(String name, String contact_number, String address){
        super(name, contact_number, address, ROLES.ADMIN);
    }

}

class Guest extends Person {
    public Guest(String name, String contact_number, String address){
        super(name, contact_number, address, ROLES.GUEST);
    }
}

class Rooms{

    Room_category category;
    private String room_number;

    public Rooms(Room_category category){
        this.category = category;
    }

    public String getRoom_number() {
        return room_number;
    }

    public void setRoom_number(String room_number) {
        this.room_number = room_number;
    }
}

class Floors{
    int floor_number;
    Map<Integer, Rooms> roomList;

    public Floors(int number){
        floor_number = number;
    }

    public void addRoom(Rooms room){ //how to restrict, so only admin can add or modify rooms
        roomList.add(room);
    }
}


/*initial things to implement
1. add floors to a building
2. add rooms to a floor
3. guest should see available room, and it price and book a room.
*/
class ServiceManger {

}

class BookingManagerService{

}

class HotelManagementActivities{
    Map<Integer, Floors> floors;

    public HotelManagementActivities(){
        floors = new HashMap<>();
    }

    public void addFloor(){
        int size = floors.size();
        Floors newFloor = new Floors(size);
    }

    public void assignRoom(Floors floor, Rooms room){
        int size =
        room.setRoom_number();
    }

    public void addRoom(int floor, Room_category category){
        int size = floors.size();
        if(floor > size || floor < 0){
            System.out.println("Enter a valid floor within the building");
        }
        else{
            Floors desiredFloor = floors.get(floor);
            Rooms newRoom = new Rooms(category);
            assignRoom(desiredFloor, newRoom);
        }
        return;
    }

}


public class HotelSystem {
    //Creating a admin user
    Admin admin1 = new Admin("AI Admin", "0100111001", "100010");
    HotelManagementActivities hotelSoftware = new HotelManagementActivities();
    hotelSoftware.addFloor();
}