import java.math.BigDecimal;

public abstract class MenuItem {
    private String name;
    private BigDecimal cost;

    public MenuItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getCost() {
        return cost;
    }

    @Override
    public String toString() {
        return "MenuItem{" +
                "name='" + name + '\'' +
                ", cost=" + cost +
                '}';
    }
}
