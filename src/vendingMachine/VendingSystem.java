class Slot{
    String slotNumber;
    Product product;
    int productQuantity; //slot capacity is overkill so i removed it

    public Slot(String slotNumber){
        this.slotNumber = slotNumber;
    }

    public void setProduct(Product product){
        if(product != null) this.product = product;
    }
}

class Rack{
    String rowNumber;
    List<Slot> slots;

    public Racks(String rowNumber){
        this.rowNumber = rowNumber;
        slots = new ArrayList<>();
    }

    public List<Slot> getSlots(){
        return slots;
    }
}

class Product{ //date of manufactured is not required for now.
    String name;
    String description;
    float mrp;
    float price;

    public product(String name, String description, float mrp, float price){
        this.name = name;
        this.description = description;
        this.mrp = mrp;
        this.price = price;
    }

    public String getName(){ //if they want to set name, let them delete and added new product
        return name;
    }
}

class Inventory{
    Set<String, Products> catalogOfProducts;

    public Inventory(){
        catalogOfProducts = new HashSet<>();
    }

    public void appendCatalog(Product product){
        String name = product.getName();
        if(!catalogOfProducts.containsKey(name)){
            catalogOfProducts.add(name, product);
        }
    }

}

class technicalService{
    public void addRack(VendingMachine vendingmachine){
        int count = vendingMachine.getInventory().length();
        Rack newRack = new Rack(Integer.toString(count+1));
        vendingMachine.add(new newRack);
    }

    public void addSlot(Rack rack){
        int count = rack.getSlots().length();
        Slot newSlot = new Slot(Integer.toString(count+1));
        rack.add(newSlot);
    }
}

//the question i have the most, how do i select the objests which are aleady in the system
class VendingMachine{ // i believe the vending machine is tightly coupled or whether the relationship is as such?
    String name;
    String address;
    List<Rack> racks;
    Inventory inventory;

    public VendingMachine(String name, String address){
        this.name = name;
        this.address = address;
        racks = new ArrayList<>();
        this.inventory = inventory;
    }

    public Inventory getInventory(){
        return inventory;
    }

    public List<Products> getProductsList(){
        return productsList;
    }
    
}


class InventoryService{ //this InventoryService would be particular to one machine only right?
    
    VendingMachine vendingMachine;

    public InventoryService(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }

    public void newProduct(String name, String description, String mrp){ //does vendingmachine class keep track of list of products?
        Product newProduct = new Product(name, description, mrp, price);
        Inventory inventory = vendingMachine.getInventory();
        inventory.appendCatalog(newProduct);
    }

    public void addProduct(Product product, Slot slot, int quantity){ //should i get slot manually and automatically?
        slot.setProduct(product);
    }

}

public class VendingSystem{
    public static void main(String[] args){
        VendingMachine machine1 = new VendingMachine();
        InventoryService inventory1 = new InventoryService(machine1);
        inventory1.newProduct("Lays Red", "Mexican Tomato", 12.50, 10, 10);
    }
}

Answers these questions:
1. we are going to manage alright? but who is going to is the question.
