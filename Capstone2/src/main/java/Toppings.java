import java.math.BigDecimal;
import java.util.List;

public class Toppings {
    private List<String> toppings;
    private BigDecimal cost;

    public Toppings(List<String> toppings) {
        this.toppings = toppings;
        this.cost = calculateToppingsCost(toppings);
    }

    public BigDecimal calculateToppingsCost(List<String> toppings){
        return null;
    }
}
