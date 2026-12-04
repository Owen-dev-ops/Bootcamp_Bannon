import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderNum;
    private List<MenuItem> menuItems = new ArrayList<>();

    public Order(int orderNum, List<MenuItem> menuItems){
        this.orderNum = orderNum;
        this.menuItems = menuItems;
    }

    public Order(int orderNum){
        this.orderNum = orderNum;
    }

    public int getOrderNum() {
        return orderNum;
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    public void addMenuItem(MenuItem menuItem){
        menuItems.add(menuItem);
    }

    public void removeMenuItem(MenuItem menuItem){
        menuItems.remove(menuItem);
    }

    public void editMenuItem(MenuItem menuItem){

    }

    public String printOrder(){
        StringBuilder sb = new StringBuilder();
        sb.append("=== Cart ===\n");
        sb.append("Order Number: ").append(orderNum).append("\n");
        sb.append("Order Info: ").append(this.getMenuItems().stream().filter(x -> !x.getName().equalsIgnoreCase("")).toList()).append("\n");
        sb.append("Order Total: $").append(this.getOrderTotal());
        return sb.toString();
    }

    public BigDecimal getOrderTotal(){
        return menuItems.stream().filter(x -> x.getCost().compareTo(BigDecimal.ZERO) > 0)
                .map(MenuItem::getCost)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
