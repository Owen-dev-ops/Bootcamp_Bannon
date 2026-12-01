import java.util.List;

public class Deli {
    private String name;
    private String address;
    private String phone;
    private List<Order> orders;
    private List<Receipt> receipts;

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

    public void setReceipts(List<Receipt> receipts){
        this.receipts = receipts;
    }

    public int newOrder(){
        return 0;
    }

    public Order updateOrder(int orderNum, String updateType, MenuItem menuitem){
        return null;
    }

    public Receipt completeOrder(int orderNum){
        return null;
    }
}
