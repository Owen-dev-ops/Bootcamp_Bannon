import java.time.LocalDateTime;

public class Receipt {
    private Order order;
    private LocalDateTime localDateTime;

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

    }
}
