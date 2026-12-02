import Helpers.ColorCodes;

import java.util.Scanner;
/*
public class UserInterface {
    private Deli deli;

    public UserInterface(Deli deli){
        this.deli = deli;
    }

    public static void run(){
        UserInterface ui = new UserInterface(DeliFileManager.getDeli());
        ui.deli.setReceipts(DeliFileManager.readReceipts());

        System.out.printf("%s%sWelcome!%s%s\n", ColorCodes.BOLD, ColorCodes.GREEN, ColorCodes.RESET);

        while(true){
            ui.displayMainMenu();
        }
    }

    public void displayMainMenu(){
        System.out.printf("\n%s%s%sStart a new order?:%s\n" +
                "%s1:%s Start new order\n" +
                "%s99:%s Exit\n------------------------------------------\n>", ColorCodes.BOLD, ColorCodes.UNDERLINE, ColorCodes.GREEN, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET, ColorCodes.YELLOW, ColorCodes.RESET);

        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();

        switch (userInput){
            case "1", "start", "new-order", "start new order", "start-new-order":
                boolean validAnswer = false;
                while(!validAnswer){
                    displayOrderingMenu();
                    // validAnswer = something returned from displayOrderMenu()
                }
                break;
            case "2", "exit":
                DeliFileManager.saveReceipts(deli);
                System.exit(0);
                break;
            default:
                System.out.println("Invalid command");
                break;
        }
    }

    public void displayOrderingMenu() {
        orderNum = ui.deli.newOrder();
    }

    public void processAddSandwich(int orderNum) {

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

    }

    public void cancelOrder(int orderNum) {

    }
}
*/