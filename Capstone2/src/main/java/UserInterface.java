import Helpers.ColorCodes;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

public class UserInterface {
    private Deli deli;

    public UserInterface(Deli deli){
        this.deli = deli;
    }

    public static void run(){
        UserInterface ui = new UserInterface(DeliFileManager.getDeli());

        System.out.printf("%s%sWelcome!%s\n", ColorCodes.BOLD, ColorCodes.GREEN, ColorCodes.RESET);

        while(true){
            ui.displayMainMenu();
        }
    }

    public void displayMainMenu(){
        System.out.printf("\n%s%s%sStart a new order?:%s\n" +
                "%s1:%s Start new order\n" +
                "%s0:%s Exit\n------------------------------------------\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.GREEN, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET);

        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();

        switch (userInput){
            case "1", "start", "new-order", "start new order", "start-new-order":
                boolean validAnswer = false;
                int orderNum = deli.newOrder();
                while(!validAnswer){
                    validAnswer = displayOrderMenu(orderNum);
                }
                break;
            case "0", "exit":
                System.out.println("Goodbye");
                DeliFileManager.saveReceipts(deli);
                System.exit(0);
                break;
            default:
                System.out.println("Invalid command");
                break;
        }
    }

    public boolean displayOrderMenu(int orderNum){
        boolean isOrderDone = false;
        System.out.printf("\n%s%s%sOrdering Menu:%s\n" +
                "%s1:%s Add sandwich\n" +
                "%s2:%s Add drink\n" +
                "%s3:%s Add chips\n" +
                "%s4:%s Checkout\n" +
                "%s5:%s Remove item\n" +
                "%s6:%s Edit item\n" +
                "%s7:%s Display cart\n" +
                "%s8:%s Cancel order\n------------------------------------------\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.GREEN, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET);

        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();

        switch (userInput){
            case "1":
                processAddSandwich(orderNum);
                break;
            case "2":
                processAddDrink(orderNum);
                break;
            case "3":
                processAddChips(orderNum);
                break;
            case "4":
                processCheckout(orderNum);
                return true;
            case "5":
                processRemoveItem(orderNum);
                break;
            case "6":
                processEditItem(orderNum);
                break;
            case "7":
                processPrintOrder(orderNum);
                break;
            case "8":
                System.out.println("Order successfully canceled");
                cancelOrder(orderNum);
                return true;
            default:
                System.out.println("Invalid command");
                break;
        }
        return isOrderDone;
    }

    public void processAddSandwich(int orderNum) {
        System.out.printf("\n%s================Menu================%s\n\n", ColorCodes.BOLD, ColorCodes.RESET);

        System.out.printf("%s%sSizes:%s small \"4\" | medium \"8\" | large \"12\"\n\n", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);

        System.out.printf("%s%sBread:%s\n", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        System.out.println("white | wheat | rye | wrap\n");

        System.out.printf("%s%sMeats%s\n", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        System.out.println(Toppings.getListOfValidMeats().stream().filter(x -> !x.equalsIgnoreCase(""))
                .collect(Collectors.joining(" | ")));
        System.out.printf("Small: $1.00, $0.50 for extra | Medium: $2.00, $1.00 for extra | Large: $3.00, $1.50 for extra\n");

        System.out.printf("\n%s%sCheeses%s\n", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        System.out.println(Toppings.getListOfValidCheeses().stream().filter(x -> !x.equalsIgnoreCase(""))
                .collect(Collectors.joining(" | ")));
        System.out.printf("Small: $0.75, $0.30 for extra | Medium: $1.50, $0.60 for extra | Large: $2.25, $0.90 for extra\n");

        System.out.printf("\n%s%sOther Toppings%s\n", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.RESET);
        System.out.println(Toppings.getListOfValidOtherToppings().stream().filter(x -> !x.equalsIgnoreCase(""))
                .collect(Collectors.joining(" | ")));
        System.out.println("Included");

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nPlease enter the name for the order:\n>");
        String orderName = scanner.nextLine().trim();

        String size = "";
        while(true){
            System.out.print("Please enter the size you would like\n>");
            size = scanner.nextLine().toLowerCase().trim();
            if(size.equalsIgnoreCase("small")){
                break;
            }else if(size.equalsIgnoreCase("medium")){
                break;
            }else if(size.equalsIgnoreCase("large")) {
                break;
            }
            System.out.print("Please enter 'small', 'medium', or 'large':\n");
        }

        String bread = "";
        while(true){
            System.out.print("Please enter the bread you would like\n>");
            bread = scanner.nextLine().toLowerCase().trim();
            if(bread.equalsIgnoreCase("white")){
                break;
            }else if(bread.equalsIgnoreCase("wheat")){
                break;
            }else if(bread.equalsIgnoreCase("rye")) {
                break;
            }else if(bread.equalsIgnoreCase("wrap")){
                break;
            }
            System.out.print("Please enter 'white', 'wheat', 'rye', or 'wrap':\n");
        }

        boolean isToasted = false;
        while(true){
            System.out.print("Would you like it toasted?:\n>");
            String userInput = scanner.nextLine().toLowerCase().trim();
            if(userInput.equalsIgnoreCase("yes")){
                isToasted = true;
                break;
            }else if(userInput.equalsIgnoreCase("no")){
                isToasted = false;
                break;
            }
            System.out.print("Please enter 'yes' or 'no':\n");
        }

        System.out.print("What toppings would you like? Please enter 'done' when done adding:\n");

        boolean isDone = false;
        Toppings newToppings = new Toppings(new ArrayList<>());
        String userInput = "";

        while(!isDone){
            while(true) {
                System.out.print(">");
                userInput = scanner.nextLine().toLowerCase().trim();
                if(newToppings.isValidMeat(userInput)){
                    newToppings.getToppings().add(userInput);
                    System.out.printf("%s added successfully\n", userInput);
                    break;
                }else if(newToppings.isValidCheese(userInput)){
                    newToppings.getToppings().add(userInput);
                    System.out.printf("%s added successfully\n", userInput);
                    break;
                }else if(newToppings.isValidOther(userInput)){
                    newToppings.getToppings().add(userInput);
                    System.out.printf("%s added successfully\n", userInput);
                    break;
                }else if(userInput.equalsIgnoreCase("done")){
                    isDone = true;
                    break;
                }else{
                    System.out.println("Invalid entry");
                }
            }
        }

        Sandwich newSandwich = new Sandwich(orderName, newToppings, bread, isToasted, size);

        deli.updateOrder(orderNum, "add", newSandwich);

        System.out.println("New sandwich added successfully, what would you like to do next?");
    }

    public void processAddDrink(int orderNum) {

    }

    public void processAddChips(int orderNum) {

    }

    public void processCheckout(int orderNum) {



        // if enough make sure to remove order after printing the receipt info. Only clear the order from orders
        // once the payment is verified to be enough
    }

    public void processRemoveItem(int orderNum) {

    }

    public void processEditItem(int orderNum) {
        System.out.println("Coming soon...");
    }

    public void processPrintOrder(int orderNum){
        Order order = deli.getOrders().stream().filter(x -> x.getOrderNum() == orderNum)
                .findFirst().orElseThrow();
        if(order.getMenuItems().isEmpty()){
            System.out.println("Empty");
        }else{
            System.out.println(order.printOrder());
        }
    }

    public void cancelOrder(int orderNum) {
        deli.getOrders().removeIf(x -> x.getOrderNum() == orderNum);
    }
}
