import java.math.BigDecimal;

public class Chips extends MenuItem{
    private String flavor;

    public Chips(String name, String flavor) {
        super(name);
        this.flavor = flavor;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public BigDecimal getCost(){
        return BigDecimal.valueOf(1.50);
    }

    @Override
    public String toString() {
        return "Chips{" +
                "Name: " + getName() +
                " flavor='" + flavor + '\'' +
                '}';
    }
}
