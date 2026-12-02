import java.math.BigDecimal;
import java.util.List;

public class Order {
    private int orderNum;
    private List<MenuItem> menuItems;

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

    public BigDecimal getOrderTotal(){
        return menuItems.stream().filter(x -> x.getCost().compareTo(BigDecimal.ZERO) > 0)
                .map(MenuItem::getCost)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
