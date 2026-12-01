import java.math.BigDecimal;

public abstract class MenuItem {
    private String name;
    private BigDecimal cost;

    public MenuItem(String name) {
        this.name = name;
        this.cost = calculateCost();
    }

    public String getName() {
        return name;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public abstract BigDecimal calculateCost();
}
