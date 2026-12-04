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

    public String printReceipt(){
        StringBuilder sb = new StringBuilder();
        sb.append("=== RECEIPT ===").append("|");
        sb.append(localDateTime).append("|");
        sb.append(order.getOrderNum()).append("|");
        sb.append(order.getMenuItems().stream().filter(x -> !x.getName().equalsIgnoreCase("")).toList()).append("|");
        sb.append(order.getOrderTotal());
        return sb.toString();
    }
}
