enum Vehicle_type {
    two_wheeler, four_wheeler
}

enum Slot_status {
    AVAILABLE, OCCUPIED, MAINTENANCE
}

class Building {
    String name;
    String address;
    List<Floor> floors;

    public Building(name, address){
        this.name = name;
        this.address = address;
        floors = new ArrayList<>();
    }

    public List<Floors> getFloorsList(){
        return floors;
    }
}

class Floor {
    String name;
    List<Slot> slots;

    public Floor(name) {
        this.name = name;
        slots = new ArrayList<>();
    }
}

class Slot {
    String name;
    Slot_status status;
    Slot_type slotType;
    Vehicle vehicle;

    pubic Slot(String name, Slot_type slotType){
        this.name = name,
        this.slotType = slotType;
        status = Slot_status.AVAILABLE;
    }

    public String getName(){
        return name;
    }

    public Slot_status getStatus(){
        return status;
    }

    public Slot_Type getSlotType(){
        return slotType;
    }

    pubic Vehicle getVehicle(){
        return vehicle;
    }

}

class Vehicle {
    String plateNumber;
    Vehicle_type vehicleType;

    public Vehicle(String plateNumber, Vehicle_type vehicleType){
        this.plateNumber = plateNumber;
        this.vehicleType = vehicleType;
    }

    public String getPlateNumber(){
        return plateNumber;
    }

    public Vehicle_type getVehicleType(){
        return vehicleType;
    }
}

class Ticker {
    String tickerId;
    dateType entryTime;
    vehicle Vehicle;
}

class ParkingServices {
    Building building;
    int count = 0;

    public ParkingSystem(Bulding building){
        this.building = building;
    }

    public Ticket parkVehicle(Vehicle vehicle){
        //should i use try catch block to show users that there is not slots available
        for(Floor floors : building.getFloorsList()){
            for(Slot slot : floors){
                if(slot.getSlotType() == vehicle.getVehicleType() && slot.getStatus() == Slot_status.AVAILABLE){
                    slot.setStatus(Slot_status.OCCUPIED);
                    return ParkingService.generateTicket(new Ticket(Integer.toString(count++), System.now(), vehicle));
                }
            }
        }
    }
}

class BuildingServices {
    Building building; //if i have doublt where to add member variable like this 
    //this of what realationship does BuildingService and Building have and who is the whole in the realtionship?
    

    public BuildingService(Building bulding){
        this.building = building;
    }

    public void addFloor(Building building, Floor floor){
        List<Floor> floors = building.getFloorsList(); //will modify this affects in buildings as well?
        floors.(floor);
    }

    public void addSlot(Floor floor){
        List<slot> slots = 
    }
}


public class ParkingTest{
    Building building1 = new Building();
    ParkingServices parkingServices = new parkingServices(building1);

    // //creating a list of slots and floors
    // List<Slot> slotsToInsert = new ArrayList<>();
    // List<Floor> floortsToInsert = new ArrayList<>();

    //if i do like this, does it mean even after deleting the building this floor would be still exist?
    //is that how is it supposed to be designed?
    Floor firstFloor = new Floor("firstFloor");
    Floot SecondFloor = new Floor("SecondFloor");

    Slot slot1 = new Slot("101");
    Slot slot2 = new Slot("102");
    Slot slot3 = new Slot("103");
    Slot slot4 = new Slot("201");
    Slot slot5 = new Slot("202");
    Slot slot6 = new Slot("203");

        
    //There are n number of logic to create slots, add the slots until the available area
    Vehicle car1 = new Vehicle();
    Ticket ticket1 = parkingSystem.parkVehicle(car1);
}