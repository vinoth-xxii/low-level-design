package parkingLLD;


import java.util.List;
import java.util.Objects;

class Building {

    private String name;
    private String address;
    private String contactNumber;
    private List<Floors> floorsList;
    private SlotAllocationSystem allocator;

    public Building(String name, String address, String ph_no, SlotAllocationSystem system){
        this.name = name;
        this.address = address;
        contactNumber = ph_no;
        floorsList = null;
        allocator = system;

    }


    public List<Floors> getFloorsList() {
        return floorsList;
    }
}

class Floors {
    private int total_capacity;
    private int total_parkable_capacity;
    public List<Slots> slotsList;
}

class Slots {
    private int slot_id;
    private String slot_type;
    private int slot_capacity;
    private boolean slot_status;
    private Vehicle vehicle;

    public boolean getStatus(){
        return slot_status;
    }

    public void setVehicle(Vehicle newVehicle){
        vehicle = newVehicle;
    }

    public Vehicle getParkedVehicle(){
        return vehicle;
    }

    public void setStatus(boolean status){
        slot_status = status;
    }
}

class Vehicle {

    private String vehicle_number;
    private String entry_date;
    private String vehicleType;
    private float cost = 10;

    public Vehicle(String number, String type){
        vehicle_number = number;
        vehicleType = type;
        entry_date = time.now();
        if(vehicleType == "bike"){
            //no changes in the cost;
        }
        else if(vehicleType == "car"){
            cost*= 1.5;
        }
        else{
            cost*=2;
        }
    }

    public String getVehicle_number() {
        return vehicle_number;
    }
}

class SlotAllocationSystem {

    private Building building;

    public Slots addVehicle(){
        Slots result = null;
        for(Floors floor : building.getFloorsList()){
            for(Slots slot : floor.slotsList){
                if(slot.getStatus()){
                    result = slot;
                    return result;
                }
            }
        }
        return result;
    }

    public void removeVehicle(Slots slot){
        slot.setStatus(false);
    }

    public Slots findVehicle(String vehicleNumber){
        Slots result = null;
        List<Floors> floorsList = building.getFloorsList();
        for(Floors floor : floorsList){
            for(Slots slot : floor.slotsList){
                if(Objects.equals(slot.getParkedVehicle().getVehicle_number(), vehicleNumber)){
                    result = slot;
                    return result;
                }
            }
        }
        return result;
    }

}

public class ParkingSystem {
    public static void run_initialise_system(){   //missed to note that, the function should be present inside the class
        SlotAllocationSystem allocSystem = new SlotAllocationSystem();
        String name = "TEXH Tower";
        String address = "Online";
        String phoneNumber = "00000011110";
        Building towerIA = new Building(name, address, phoneNumber, allocSystem);
    }

    public static void main(String[] args){
        run_initialise_system();

    }

}
