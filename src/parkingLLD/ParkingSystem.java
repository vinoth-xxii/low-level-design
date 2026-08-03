package parkingLLD;


import java.util.HashMap;
import java.util.List;
import java.util.Objects;

import java.time.LocalDateTime;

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

    public void addFloor(Floors floor){
        floorsList.add(floor);
    }

    public void parkVehicle(Vehicle vehicle){
        allocator.addVehicle(this, vehicle);
    }

}

enum VehicleType {
    BIKE, CAR, OTHERS
}

//HashMap<VehicleType, Integer> vehicleArea = new HashMap<>();

class Floors {
    private int floor_level;
    private int total_capacity;
    private int total_parkable_capacity;
    public List<Slots> slotsList;

    public Floors(int level, int capacity){
        this.total_capacity = capacity;
        this.floor_level = level;
    }

    //lets store the area of particular slot in dictionary
    //can abstract or interface resolve this issue
    public void addSlots(VehicleType type, int count, int area){
        int incoming_capacity = area * count;
        if(incoming_capacity > total_capacity){
            throw new RuntimeException("Not much space present, try reducing count");
        }
        else{
            for(int i = 0; i < count; i++){
                slotsList.add(new Slots());
            }
            total_capacity-=incoming_capacity;
            total_parkable_capacity += incoming_capacity;
        }
    }

    public void occupyCapacity(VehicleType type){
        if(type == VehicleType.BIKE){
            total_parkable_capacity -= 2;
        }
        else if(type == VehicleType.CAR){
            total_parkable_capacity -= 4;
        }
        else{
            total_parkable_capacity -= 10;
        }
    }

    public void releaseCapacity(VehicleType type){
        if(type == VehicleType.BIKE){
            total_parkable_capacity += 2;
        }
        else if(type == VehicleType.CAR){
            total_parkable_capacity += 4;
        }
        else{
            total_parkable_capacity += 10;
        }
    }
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
    private LocalDateTime entry_time;
    private VehicleType vehicleType;
    private float cost = 10;

    public Vehicle(String number, VehicleType type){
        vehicle_number = number;
        vehicleType = type;
        entry_time = LocalDateTime.now();
        if(vehicleType == VehicleType.BIKE){
           //pass
        }
        else if(vehicleType == VehicleType.CAR){
            cost*=1.5;
        }
        else{
            cost*=2;
        }
    }

    public String getVehicle_number() {
        return vehicle_number;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}

class SlotAllocationSystem {

    public Slots addVehicle(Building building, Vehicle vehicle){
        Slots result = null;
        for(Floors floor : building.getFloorsList()){
            for(Slots slot : floor.slotsList){
                if(slot.getStatus()){
                    floor.occupyCapacity(vehicle.getVehicleType());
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

    public Slots findVehicle(Building building, String vehicleNumber){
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

    public static void main(String[] args){
        SlotAllocationSystem allocSystem = new SlotAllocationSystem();
        String name = "TEXH Tower";
        String address = "Online";
        String phoneNumber = "00000011110";
        Building towerIA = new Building(name, address, phoneNumber, allocSystem);

        Floors floor1 = new Floors(1, 1200);
        towerIA.addFloor(floor1);
        floor1.addSlots(VehicleType.BIKE, 10, 2);
        floor1.addSlots(VehicleType.CAR, 10, 4);
        floor1.addSlots(VehicleType.OTHERS, 10, 10);

        //Adding vehicle in the parking should be creating ticket also right?
        Vehicle bike1 = new Vehicle("CSD-FDS-09", VehicleType.BIKE);
        towerIA.parkVehicle(bike1);
    }

}
