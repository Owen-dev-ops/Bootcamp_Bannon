import Helpers.ColorCodes;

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

    }

    public void displayOrderingMenu() {

    }

    public void processNewOrder() {

    }

    public void processAddSandwich(int orderNum) {

    }

    public void processAddDrink(int orderNum) {

    }

    public void processAddChips(int orderNum) {

    }

    public void processCheckout(int orderNum) {

    }

    public void processRemoveItem(int orderNum) {

    }

    public void processEditItem(int orderNum) {

    }

    public void cancelOrder(int orderNum) {

    }
}
