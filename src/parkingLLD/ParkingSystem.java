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
    private List<Slots> slotsList;
}

class Slots {
    private int slot_id;
    private String slot_type;
    private int slot_capacity;
    private boolean slot_status;
}

class Vehicle {

    private String vehicle_number;
    private String entry_date;
    private String vehicleType;
    private float cost;

}

class SlotAllocationSystem {

    public Slot addVehicle(){

    }

    public void removeVehicle(){

    }

    public Slot findVehicle(){

    }

}

public class ParkingSystem {

}
