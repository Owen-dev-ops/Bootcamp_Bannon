import java.time.LocalDateTime;

public class Receipt {
    private final Order order;
    private final LocalDateTime localDateTime;

    public Receipt(Order order, LocalDateTime localDateTime) {
        this.order = order;
        this.localDateTime = localDateTime;
    }

    public Order getOrder() {
        return order;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void printReceipt(){
        // print date at top
        System.out.printf("%s\n", localDateTime);
        System.out.printf("%s\n", order.getOrderNum());
        System.out.println(order.getMenuItems().stream().filter(x -> !x.getName().equalsIgnoreCase("")).toList());
        System.out.printf("%s\n", order.getOrderTotal());
    }
}
