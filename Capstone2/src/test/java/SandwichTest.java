import org.junit.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class SandwichTest {
    @Test
    public void toppingsCostForSmallSize(){
        // Arrange
        Toppings toppingsTest = new Toppings(new ArrayList<>(List.of("steak", "ham", "american", "provolone", "lettuce", "peppers", "onions", "mayo")));
        Sandwich sandwichTestSmall = new Sandwich("Johns Sandwich", toppingsTest, "rye", true, "small");
        Sandwich sandwichTestMedium = new Sandwich("Johns Sandwich", toppingsTest, "rye", true, "medium");
        Sandwich sandwichTestLarge = new Sandwich("Johns Sandwich", toppingsTest, "rye", true, "large");

        // Act
        BigDecimal sandwichCostSmall = sandwichTestSmall.getCost();
        BigDecimal sandwichCostMedium = sandwichTestMedium.getCost();
        BigDecimal sandwichCostLarge = sandwichTestLarge.getCost();

        // Assert
        assertEquals(BigDecimal.valueOf(8.05), sandwichCostSmall);
        assertEquals(BigDecimal.valueOf(12.10), sandwichCostMedium);
        assertEquals(BigDecimal.valueOf(16.15), sandwichCostLarge);
    }
}