import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;


public class DrinkTest {
    @Test
    public void toppingsCostForSmallSize(){
        // Arrange
        Drink drinkTestSmall = new Drink("tea", "small", "sweet");
        Drink drinkTestMedium = new Drink("tea", "medium", "sweet");
        Drink drinkTestLarge = new Drink("tea", "large", "sweet");

        // Act
        BigDecimal drinkCostSmall = drinkTestSmall.getCost();
        BigDecimal drinkCostMedium = drinkTestMedium.getCost();
        BigDecimal drinkCostLarge = drinkTestLarge.getCost();

        // Assert
        assertEquals(BigDecimal.valueOf(2), drinkCostSmall);
        assertEquals(BigDecimal.valueOf(2.5), drinkCostMedium);
        assertEquals(BigDecimal.valueOf(3), drinkCostLarge);
    }
}