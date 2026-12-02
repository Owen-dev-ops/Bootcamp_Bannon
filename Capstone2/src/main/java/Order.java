import java.util.List;

public class Order {
    private int orderNum;
    private List<MenuItem> menuItems;

    public Order(int orderNum, List<MenuItem> menuItems){
        this.orderNum = orderNum;
        this.menuItems = menuItems;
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
}
