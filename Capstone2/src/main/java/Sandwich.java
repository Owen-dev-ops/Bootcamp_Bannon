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
    public BigDecimal getCost(){
        BigDecimal baseCost = BigDecimal.ZERO;
        if(size.equalsIgnoreCase("small")){
            baseCost = BigDecimal.valueOf(5.50);
        }else if(size.equalsIgnoreCase("medium")){
            baseCost = BigDecimal.valueOf(7);
        }else if(size.equalsIgnoreCase("large")){
            baseCost = BigDecimal.valueOf(8.50);
        }

        return toppingsList.getToppingsCost(size).add(baseCost);
    }

    @Override
    public String toString() {
        return "Sandwich: " +
                "Name: " + getName() +
                " Toppings List: " + toppingsList +
                ", Bread:' " + bread + '\'' +
                ", Is Toasted?: " + isToasted +
                ", Size:' " + size + '\'' +
                '}';
    }
}
