import org.junit.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class ToppingsTest {
    @Test
    public void toppingsCostForSmallSize(){
        // Arrange
        Toppings toppingsTest = new Toppings(new ArrayList<>(List.of("steak", "ham", "american", "provolone", "lettuce", "peppers", "onions", "mayo")));


        // Act
        BigDecimal toppingTestCostSmall = toppingsTest.getToppingsCost("small");
        BigDecimal toppingTestCostMedium = toppingsTest.getToppingsCost("medium");
        BigDecimal toppingTestCostLarge = toppingsTest.getToppingsCost("large");

        // Assert
        assertEquals(BigDecimal.valueOf(2.55), toppingTestCostSmall);
        assertEquals(BigDecimal.valueOf(5.10), toppingTestCostMedium);
        assertEquals(BigDecimal.valueOf(7.65), toppingTestCostLarge);
    }
}