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
    public BigDecimal getCost(){
        BigDecimal baseCost = BigDecimal.ZERO;
        if(size.equalsIgnoreCase("small")){
            baseCost = BigDecimal.valueOf(2);
        }else if(size.equalsIgnoreCase("medium")){
            baseCost = BigDecimal.valueOf(2.5);
        }else if(size.equalsIgnoreCase("large")){
            baseCost = BigDecimal.valueOf(3);
        }
        return baseCost;
    }

    @Override
    public String toString() {
        return "Drink{" +
                "Name: " + getName() +
                " size='" + size + '\'' +
                ", flavor='" + flavor + '\'' +
                '}';
    }
}
