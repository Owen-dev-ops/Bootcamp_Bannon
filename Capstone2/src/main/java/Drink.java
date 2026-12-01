import java.math.BigDecimal;

public class Drink extends MenuItem{
    private String size;
    private String flavor;

    public Drink(String name, String size, String flavor) {
        super(name);
        this.size = size;
        this.flavor = flavor;
    }

    public String getFlavor() {
        return flavor;
    }

    public String getSize() {
        return size;
    }

    @Override
    public BigDecimal calculateCost(){
        return null;
    }
}
