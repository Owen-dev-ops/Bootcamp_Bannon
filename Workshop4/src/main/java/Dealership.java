import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Dealership {
    private String name;
    private String address;
    private String phone;
    private ArrayList<Vehicle> inventory;
    private ArrayList<Contract> contracts;

    public Dealership(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public ArrayList<Vehicle> getInventory() {
        return inventory;
    }

    public void setInventory(List<Vehicle> inventory){
        this.inventory = new ArrayList<>(inventory);
    }

    public void setContracts(List<Contract> contracts){ this.contracts = new ArrayList<>(contracts);}

    public ArrayList<Contract> getContracts() { return contracts; }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }


    public List<Vehicle> getVehiclesByPrice(BigDecimal min, BigDecimal max) {
        List<Vehicle> results = new ArrayList<>();
        for(Vehicle vehicle : inventory){
            if(vehicle.getPrice().compareTo(min) >= 0 && vehicle.getPrice().compareTo(max) <= 0){
                results.add(vehicle);
            }
        }
        return results;
    }

    public List<Vehicle> getVehiclesByMakeModel(String makeAndModel){
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle vehicle : inventory) {
            String combinedMakeModel = (vehicle.getMake() + " " + vehicle.getModel()).toLowerCase();
            if (combinedMakeModel.contains(makeAndModel)) {
                results.add(vehicle);
            }else if(vehicle.getMake().toLowerCase().contains(makeAndModel) || vehicle.getModel().toLowerCase().contains(makeAndModel)){
                results.add(vehicle);
            }
        }
        return results;
    }

    public List<Vehicle> getVehiclesByYear(int min, int max){
        List<Vehicle> results = new ArrayList<>();
        for(Vehicle vehicle : inventory){
            if(vehicle.getYear() >= min && vehicle.getYear() <= max){
                results.add(vehicle);
            }
        }
        return results;
    }

    public List<Vehicle> getVehiclesByColor(String color){
        List<Vehicle> results = new ArrayList<>();
        for(Vehicle vehicle : inventory){
            if(vehicle.getColor().toLowerCase().contains(color)){
                results.add(vehicle);
            }
        }
        return results;
    }

    public List<Vehicle> getVehiclesByMileage(int min, int max){
        List<Vehicle> results = new ArrayList<>();
        for(Vehicle vehicle : inventory){
            if(vehicle.getOdometer() >= min && vehicle.getOdometer() <= max){
                results.add(vehicle);
            }
        }
        return results;
    }

    public List<Vehicle> getVehiclesByType(String vehicleType){
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle vehicle : inventory) {
            if (vehicle.getVehicleType().toLowerCase().contains(vehicleType)) {
                results.add(vehicle);
            }
        }
        return results;
    }

    public List<Vehicle> getAllVehicles(){
        return this.inventory;
    }

    public void addVehicle(Vehicle vehicle){
        inventory.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle){
        inventory.remove(vehicle);
    }

    public void addContract(Contract contract){
        contracts.add(contract);
    }
}
