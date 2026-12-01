import java.math.BigDecimal;

public class Sandwich extends MenuItem{
    private Toppings toppingsList;
    private String bread;
    private boolean isToasted;
    private String size;

    public Sandwich(String name, Toppings toppingsList, String bread, boolean isToasted, String size) {
        super(name);
        this.toppingsList = toppingsList;
        this.bread = bread;
        this.isToasted = isToasted;
        this.size = size;
    }

    public Toppings getToppingsList() {
        return toppingsList;
    }

    public String getBread() {
        return bread;
    }

    public boolean isToasted() {
        return isToasted;
    }

    public String getSize() {
        return size;
    }

    @Override
    public BigDecimal calculateCost(){
        return null;
    }
}
