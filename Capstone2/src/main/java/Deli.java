import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Deli {
    private String name;
    private String address;
    private String phone;
    private List<Order> orders = new ArrayList<>();
    private List<Receipt> receipts = new ArrayList<>();

    public Deli(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public List<Receipt> getReceipts() {
        return receipts;
    }

    public int newOrder(){
        Order newOrder = new Order(orders.size() + 1);
        orders.add(newOrder);
        return orders.size();
    }

    public void updateOrder(int orderNum, String updateType, MenuItem menuItem){
        if(updateType.equalsIgnoreCase("add")){
            orders.stream().filter(x -> x.getOrderNum() == orderNum)
                    .findFirst()
                    .ifPresent(order -> order.getMenuItems().add(menuItem));
        }else if(updateType.equalsIgnoreCase("remove")){
            orders.stream().filter(x -> x.getOrderNum() == orderNum)
                    .findFirst()
                    .ifPresent(order -> order.getMenuItems().remove(menuItem));
        }else if(updateType.equalsIgnoreCase("cancel")){
            orders.removeIf(o -> o.getOrderNum() == orderNum);
        }
        // TODO: Add logic to allow user to edit their current order without having to remove the item and re-enter it
    }

    public Receipt completeOrder(int orderNum){
        LocalDateTime localDateTime = LocalDateTime.now();
        Receipt newReceipt = new Receipt(orders.stream().filter(x -> x.getOrderNum() == orderNum).findFirst().orElseThrow(), localDateTime);
        receipts.add(newReceipt);
        return newReceipt;
    }
}
