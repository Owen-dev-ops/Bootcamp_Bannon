import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import JavaHelpers.ColorCodes;

public class UserInterface {
    private Dealership dealership;

    public UserInterface(Dealership dealership) {
        this.dealership = dealership;
    }

    public static void run() {
        UserInterface ui = new UserInterface(DealershipFileManager.getDealership());
        ui.dealership.setInventory(DealershipFileManager.readInventory());
        ui.dealership.setContracts(ContractDataManager.readContracts());

        System.out.printf("%sWelcome to LotFinder%s\n", ColorCodes.GREEN_BACKGROUND, ColorCodes.RESET);
        while(true){
            ui.display();
        }
    }

    public void display() {
        System.out.printf("\n%s%s%sLotFinder:%s\n" +
                "%s1:%s Find Vehicles within a price range\n" +
                "%s2:%s Find vehicles by make / model\n" +
                "%s3:%s Find vehicles by year range\n" +
                "%s4:%s Find vehicles by color\n" +
                "%s5:%s Find vehicles by mileage range\n" +
                "%s6:%s Find vehicles by type (car, truck, SUV, van)\n" +
                "%s7:%s List ALL vehicles\n" +
                "%s8:%s Add a vehicle\n" +
                "%s9:%s Remove a vehicle\n" +
                "%s10:%s Sell / Lease a vehicle\n" +
                "%s99:%s Quit\n------------------------------------------\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.GREEN, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET,ColorCodes.YELLOW, ColorCodes.RESET,ColorCodes.YELLOW, ColorCodes.RESET,ColorCodes.YELLOW, ColorCodes.RESET,ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET);

        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();

        // switch case for userInput matching there input to the correct process function
        switch (userInput){
            case "1", "price-range":
                processGetByPriceRequest();
                break;
            case "2", "make-model":
                processGetByMakeModelRequest();
                break;
            case "3", "year-range":
                processGetByYearRequest();
                break;
            case "4", "color":
                processGetByColorRequest();
                break;
            case "5", "mileage-range":
                processGetByMileageRequest();
                break;
            case "6", "type":
                processGetByVehicleRequest();
                break;
            case "7", "show-all":
                processGetAllVehiclesRequest();
                break;
            case "8", "add-vehicle":
                processAddVehicleRequest();
                break;
            case "9", "remove-vehicle":
                processRemoveVehicleRequest();
                break;
            case "10", "sell-or-lease-vehicle":
                processSaleLeaseVehicleRequest();
                break;
            case "99", "quit":
                System.out.println("Goodbye");
                DealershipFileManager.saveDealership(dealership);
                ContractDataManager.saveContracts(dealership);
                System.exit(0);
                break;
        }
    }

    public void processGetByPriceRequest() {
        Scanner scanner = new Scanner(System.in);
        boolean validAnswer = false;
        BigDecimal zero = new BigDecimal(0);
        BigDecimal low = null;
        BigDecimal high = null;
        
        // Get low price and validate users input
        while(!validAnswer){
            System.out.printf("%s%sEnter low price%s: \n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            try{
                low = scanner.nextBigDecimal();
                if(low.compareTo(zero) == -1){
                    System.out.println("Low price must be positive");
                    throw new RuntimeException();
                }
                validAnswer = true;
            }catch(Exception ex){
                scanner.nextLine();
                System.out.println("Please enter a valid dollar amount");
            }
        }
        validAnswer = false;

        // get high price and validate users input
        while(!validAnswer){
            System.out.printf("%s%sEnter high price%s: \n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            try{
                high = scanner.nextBigDecimal();
                if(high.compareTo(zero) == -1){
                    System.out.println("High price must be positive");
                    throw new RuntimeException();
                }else if(high.compareTo(low) == -1){
                    System.out.println("High price must be higher than low price");
                    throw new RuntimeException();
                }
                validAnswer = true;
            }catch(Exception ex){
                scanner.nextLine();
                System.out.println("Please enter a valid dollar amount");
            }
        }

        List<Vehicle> searchResults = new ArrayList<>();
        searchResults = List.copyOf(dealership.getVehiclesByPrice(low, high));

        displayVehicles(searchResults);
    }

    public void processGetByMakeModelRequest() {
        Scanner scanner = new Scanner(System.in);
        List <Vehicle> searchResults = new ArrayList<>();

        System.out.printf("%s%sEnter the make and model%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        String makeAndModel = scanner.nextLine().trim().toLowerCase();
        searchResults = List.copyOf(dealership.getVehiclesByMakeModel(makeAndModel));

        displayVehicles(searchResults);
    }

    public void processGetByYearRequest() {
        Scanner scanner = new Scanner(System.in);
        List<Vehicle> searchResults = new ArrayList<>();
        String userInput = "";
        boolean validAnswer = false;
        int lowYear = 0;
        int highYear = 0;

        while(!validAnswer){
            System.out.printf("%s%sEnter vehicle year (low)%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            validAnswer = validateInt(userInput);
        }
        lowYear = Integer.parseInt(userInput);
        validAnswer = false;

        while(!validAnswer) {
            System.out.printf("%s%sEnter vehicle year (high)%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            if(validateInt(userInput)){
                if(Integer.parseInt(userInput) < lowYear){
                    System.out.println("Please enter a year greater than the low year");
                }else{
                    validAnswer = true;
                }
            }
        }
        highYear = Integer.parseInt(userInput);

        searchResults = List.copyOf(dealership.getVehiclesByYear(lowYear, highYear));
        displayVehicles(searchResults);
    }

    public void processGetByColorRequest() {
        Scanner scanner = new Scanner(System.in);
        List<Vehicle> searchResults = new ArrayList<>();
        boolean validAnswer = false;

        System.out.printf("%s%sEnter vehicle color%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        String color = scanner.nextLine().trim().toLowerCase();
        searchResults = dealership.getVehiclesByColor(color);
        displayVehicles(searchResults);
    }

    public void processGetByMileageRequest() {
        Scanner scanner = new Scanner(System.in);
        List<Vehicle> searchResults = new ArrayList<>();
        String userInput = "";
        boolean validAnswer = false;
        int lowMileage = 0;
        int highMileage = 0;

        while(!validAnswer){
            System.out.printf("%s%sEnter mileage (low)%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            validAnswer = validateInt(userInput);
        }
        lowMileage = Integer.parseInt(userInput);
        validAnswer = false;

        while(!validAnswer){
            System.out.printf("%s%sEnter mileage (high)%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            if(validateInt(userInput)){
                if(Integer.parseInt(userInput) < lowMileage){
                    System.out.println("Please enter a mileage greater than the low mileage");
                }else{
                    validAnswer = true;
                }
            }
        }
        highMileage = Integer.parseInt(userInput);

        searchResults = List.copyOf(dealership.getVehiclesByMileage(lowMileage, highMileage));
        displayVehicles(searchResults);
    }

    public void processGetByVehicleRequest() {
        Scanner scanner = new Scanner(System.in);
        List <Vehicle> searchResults = new ArrayList<>();

        System.out.printf("%s%sEnter the vehicle type%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        String type = scanner.nextLine().trim().toLowerCase();
        searchResults = dealership.getVehiclesByType(type);

        displayVehicles(searchResults);
    }

    public void processGetAllVehiclesRequest() {
        System.out.printf("\n%s%sAll Vehicles%s:\n ", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        displayVehicles(dealership.getAllVehicles());
    }

    public void processAddVehicleRequest() {
        boolean validAnswer = false;
        String userInput = "";
        Scanner scanner = new Scanner(System.in);
        Vehicle newVehicle = null;
        int vin;
        int year;
        String make;
        String model;
        String vehicleType;
        String color;
        int odometer;
        BigDecimal price = null;

        System.out.printf("%s%sAdding New Vehicle%s:\n", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);

        while(!validAnswer){
            System.out.printf("%s%sEnter vin%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            validAnswer = validateInt(userInput);
        }
        vin = Integer.parseInt(userInput);
        validAnswer = false;

        while(!validAnswer){
            System.out.printf("%s%sYear%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            validAnswer = validateInt(userInput);
        }
        year = Integer.parseInt(userInput);
        validAnswer = false;

        System.out.printf("%s%sMake%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        make = scanner.nextLine().trim().toLowerCase();

        System.out.printf("%s%sModel%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        model = scanner.nextLine().trim().toLowerCase();

        System.out.printf("%s%sVehicle Type%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        vehicleType = scanner.nextLine().trim().toLowerCase();

        System.out.printf("%s%sColor%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        color = scanner.nextLine().trim().toLowerCase();

        while(!validAnswer){
            System.out.printf("%s%sOdometer%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            validAnswer = validateInt(userInput);
        }
        odometer = Integer.parseInt(userInput);
        validAnswer = false;

        while(!validAnswer){
            System.out.printf("%s%sPrice%s: \n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            try{
                price = scanner.nextBigDecimal();
                if(price.compareTo(BigDecimal.ZERO) == -1){
                    System.out.println("Price must be positive");
                    throw new RuntimeException();
                }
                validAnswer = true;
            }catch(Exception ex){
                scanner.nextLine();
                System.out.println("Please enter a valid dollar amount");
            }
        }

        try {
            newVehicle = new Vehicle(vin, year, make, model, vehicleType, color, odometer, price);
        } catch (Exception ex) {
            System.out.printf("\nINVALID NEW VEHICLE ENTRY\nExample Format:\n" +
                    "VIN: 1G1AF1F57A7192174\n" +
                    "Year: 2012\n" +
                    "Make: Honda\n" +
                    "Model: Civic\n" +
                    "Vehicle Type: Car\n" +
                    "Color: Blue\n" +
                    "Odometer: 50575\n" +
                    "Price: 36,075.00\n");
        }
        dealership.addVehicle(newVehicle);
    }

    // TODO: Ask the user to confirm before removing.
    public void processRemoveVehicleRequest() {
        boolean validAnswer = false;
        String userInput = "";
        Scanner scanner = new Scanner(System.in);
        int vin;
        int year;
        Vehicle vehicleToRemove = null;
        System.out.printf("%s%sRemoving Vehicle%s:\n", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);

        while(!validAnswer){
            System.out.printf("%s%sEnter vin%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            validAnswer = validateInt(userInput);
        }
        vin = Integer.parseInt(userInput);
        validAnswer = false;

        while(!validAnswer){
            System.out.printf("%s%sYear%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
            userInput = scanner.nextLine();
            validAnswer = validateInt(userInput);
        }
        year = Integer.parseInt(userInput);

        boolean inInventory = false;

        for(Vehicle vehicle : dealership.getInventory()){
            if(vehicle.getVin() == vin && vehicle.getYear() == year){
                System.out.println("Vehicle removed successfully");
                inInventory = true;
                vehicleToRemove = vehicle;
            }
        }
        dealership.removeVehicle(vehicleToRemove);

        if(!inInventory){
            System.out.println("No vehicle found");
        }
    }

    public void processSaleLeaseVehicleRequest(){
        Scanner scanner = new Scanner(System.in);
        boolean validAnswer = false;
        boolean inInventory = false;
        boolean financing = false;
        String userInput = "";
        String contractType = "";
        String name = "";
        String email = "";
        int vin = 0;
        int year = 0;

        System.out.printf("\n%s%s%sWould you like to process a sale or lease?:%s\n" +
                "%s1:%s Sale\n" +
                "%s2:%s Lease\n" +
                "%s3:%s Back\n------------------------------------------\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.GREEN, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET);
        userInput = scanner.nextLine();

        while(!validAnswer){
            switch (userInput) {
                case "1", "sale":
                    System.out.printf("%sSale:%s\n", ColorCodes.BOLD, ColorCodes.RESET);
                    contractType = "SALE";
                    while(!validAnswer){
                        System.out.printf("%s%sEnter the vehicles vin%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                        userInput = scanner.nextLine();
                        validAnswer = validateInt(userInput);
                    }
                    vin = Integer.parseInt(userInput);
                    validAnswer = false;

                    while(!validAnswer){
                        System.out.printf("%s%sEnter the vehicles year%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                        userInput = scanner.nextLine();
                        validAnswer = validateInt(userInput);
                    }
                    year = Integer.parseInt(userInput);
                    validAnswer = false;

                    System.out.printf("%s%sEnter customers name:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                    name = scanner.nextLine().trim();

                    System.out.printf("%s%sEnter customers email:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                    email = scanner.nextLine().trim();

                    System.out.printf("%s%sIs the customer financing%s (yes/no):\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                    while(!validAnswer){
                        userInput = scanner.nextLine().trim();
                        if(userInput.equalsIgnoreCase("yes")){
                            financing = true;
                            validAnswer = true;
                        }else if (userInput.equalsIgnoreCase("no")){
                            financing = false;
                            validAnswer = true;
                        }else{
                            System.out.println("Please enter yes or no:\n>");
                        }
                    }
                    break;
                case "2", "lease":
                    contractType = "LEASE";
                    System.out.printf("%sLease:%s\n", ColorCodes.BOLD, ColorCodes.RESET);
                    while(!validAnswer){
                        System.out.printf("%s%sEnter the vehicles vin%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                        userInput = scanner.nextLine();
                        validAnswer = validateInt(userInput);
                    }
                    vin = Integer.parseInt(userInput);
                    validAnswer = false;

                    while(!validAnswer){
                        System.out.printf("%s%sEnter the vehicles year%s:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                        userInput = scanner.nextLine();
                        validAnswer = validateInt(userInput);
                    }
                    year = Integer.parseInt(userInput);

                    System.out.printf("%s%sEnter customers name:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                    name = scanner.nextLine().trim();

                    System.out.printf("%s%sEnter customers email:\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
                    email = scanner.nextLine().trim();

                    validAnswer = true;
                    break;
                case "3", "back":
                    System.out.println("Returning to menu...");
                    return;
                default:
                    System.out.println("Please enter sale, lease, or back");
                    break;
            }

            Vehicle contractedVehicle = null;
            Contract newContract = null;
            for(Vehicle vehicle : dealership.getInventory()){
                if(vehicle.getVin() == vin && vehicle.getYear() == year){
                    inInventory = true;
                    contractedVehicle = vehicle;
                }
            }
            if(!inInventory){
                System.out.println("No vehicle found, please try again");
            }else{
                dealership.removeVehicle(contractedVehicle);
                if(contractType.equalsIgnoreCase("sale")){
                    newContract = new SalesContract(LocalDate.now(), name, email, contractedVehicle, financing);
                }else{
                    newContract = new LeaseContract(LocalDate.now(), name, email, contractedVehicle);
                }
                System.out.println("New contracted completed successfully");
                dealership.addContract(newContract);
            }
        }
    }

    private void displayVehicles(List<Vehicle> vehicles){
        if(vehicles.isEmpty()){
            System.out.println("-----------------------\nNo search results\n-----------------------");
        }else{
            System.out.printf("\n%s%sSearch Results%s:\n ", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        }
        for(Vehicle vehicle : vehicles){
            vehicle.printVehicleInfo();
        }
    }

    // TODO: Consolidate repetitive user input validation code above within the process methods
    private boolean validateInt(String input) {
        boolean validAnswer = false;
        try{
            int num = Integer.parseInt(input);
            if(num < 0){
                System.out.println("Input must be positive");
                throw new RuntimeException();
            }
            validAnswer = true;
        }catch(Exception ex){
            System.out.println("Please enter a valid integer value");
        }
        return validAnswer;
    }

    private boolean validateGreaterThanInt(int input){
        return true;
    }

    private boolean validateBigDecimal(BigDecimal input){
        return true;
    }

    private boolean validateGreaterThanBigDecimal(){
        return true;
    }

}
