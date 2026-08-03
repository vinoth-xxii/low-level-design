package parkingLLD;


import java.util.List;

class Building {
    private String name;
    private String address;
    private int contactNumber;
    private List<Floors> floorsList;
    private SlotAllocationSystem allocator;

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

    public boolean getStatus(){
        return slot_status;
    }

    public void setStatus(boolean status){
        slot_status = status;
    }
}

class Vehicle {

    private String vehicle_number;
    private String entry_date;
    private String vehicleType;
    private float cost;

}

class SlotAllocationSystem {

    public Slots addVehicle(List<Floors> floorsList){
        Slots result = null;
        for(Floors floor : floorsList){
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

    public Slots findVehicle(){

    }

}

public class ParkingSystem {

}
