import java.math.BigDecimal;
import java.util.List;

public class Toppings {
    private List<String> toppings;
    private static final List<String> listOfValidMeats = List.of("steak", "ham", "salami", "roastbeef", "chicken", "bacon");
    private static final List<String> listOfValidCheeses = List.of("american", "provolone", "cheddar", "swiss");
    private static final List<String> listOfValidOtherToppings = List.of("lettuce", "peppers", "onions", "tomatoes", "jalapenos", "cucumbers", "pickles", "guacamole", "mushrooms", "mayo", "mustard", "ketchup", "italian", "thousand island", "vinaigrette", "au jus", "sauce");

    public Toppings(List<String> toppings) {
        this.toppings = toppings;
    }

    public List<String> getToppings() {
        return toppings;
    }

    public static List<String> getListOfValidMeats() {
        return listOfValidMeats;
    }

    public static List<String> getListOfValidCheeses() {
        return listOfValidCheeses;
    }

    public static List<String> getListOfValidOtherToppings() {
        return listOfValidOtherToppings;
    }

    public boolean isValidMeat(String topping){
        if(!listOfValidMeats.contains(topping)){
            return false;
        }else{
            return true;
        }
    }

    public boolean isValidCheese(String topping){
        if(!listOfValidCheeses.contains(topping)){
            return false;
        }else{
            return true;
        }
    }

    public boolean isValidOther(String topping){
        if(!listOfValidOtherToppings.contains(topping)){
            return false;
        }else{
            return true;
        }
    }

    public BigDecimal getToppingsCost(String size){
        var listOfMeats = toppings.stream().filter(listOfValidMeats::contains).toList();
        var listOfCheeses = toppings.stream().filter(listOfValidCheeses::contains).toList();

        BigDecimal meatCost = BigDecimal.ZERO;
        BigDecimal cheeseCost = BigDecimal.ZERO;
        if(size.equalsIgnoreCase("small")){
            if(listOfMeats.isEmpty()){
                meatCost = BigDecimal.ZERO;
            }else if(listOfMeats.size() == 1){
                meatCost = BigDecimal.ONE;
            }else if(listOfMeats.size() > 1){
                meatCost = BigDecimal.ONE;
                meatCost = meatCost.add(BigDecimal.valueOf(listOfMeats.size() - 1).multiply(BigDecimal.valueOf(0.50)));
            }

            if(listOfCheeses.isEmpty()){
                cheeseCost = BigDecimal.ZERO;
            }else if(listOfCheeses.size() == 1){
                cheeseCost = BigDecimal.valueOf(0.75);
            }else if(listOfCheeses.size() > 1){
                cheeseCost = BigDecimal.valueOf(0.75);
                cheeseCost = cheeseCost.add(BigDecimal.valueOf(listOfCheeses.size() - 1).multiply(BigDecimal.valueOf(0.30)));
            }
        }else if(size.equalsIgnoreCase("medium")){
            if(listOfMeats.isEmpty()){
                meatCost = BigDecimal.ZERO;
            }else if(listOfMeats.size() == 1){
                meatCost = BigDecimal.valueOf(2);
            }else if(listOfMeats.size() > 1){
                meatCost = BigDecimal.valueOf(2);
                meatCost = meatCost.add(BigDecimal.valueOf(listOfMeats.size() - 1).multiply(BigDecimal.valueOf(1)));
            }

            if(listOfCheeses.isEmpty()){
                cheeseCost = BigDecimal.ZERO;
            }else if(listOfCheeses.size() == 1){
                cheeseCost = BigDecimal.valueOf(1.50);
            }else if(listOfCheeses.size() > 1){
                cheeseCost = BigDecimal.valueOf(1.50);
                cheeseCost = cheeseCost.add(BigDecimal.valueOf(listOfCheeses.size() - 1).multiply(BigDecimal.valueOf(0.60)));
            }
        }else if(size.equalsIgnoreCase("large")){
            if(listOfMeats.isEmpty()){
                meatCost = BigDecimal.ZERO;
            }else if(listOfMeats.size() == 1){
                meatCost = BigDecimal.valueOf(3);
            }else if(listOfMeats.size() > 1){
                meatCost = BigDecimal.valueOf(3);
                meatCost = meatCost.add(BigDecimal.valueOf(listOfMeats.size() - 1).multiply(BigDecimal.valueOf(1.50)));
            }

            if(listOfCheeses.isEmpty()){
                cheeseCost = BigDecimal.ZERO;
            }else if(listOfCheeses.size() == 1){
                cheeseCost = BigDecimal.valueOf(2.25);
            }else if(listOfCheeses.size() > 1){
                cheeseCost = BigDecimal.valueOf(2.25);
                cheeseCost = cheeseCost.add(BigDecimal.valueOf(listOfCheeses.size() - 1).multiply(BigDecimal.valueOf(0.90)));
            }
        }
        return meatCost.add(cheeseCost);
    }

    @Override
    public String toString() {
        return "Toppings{" +
                "toppings=" + toppings +
                '}';
    }
}
