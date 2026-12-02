import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;

class ChipsTest {
    @Test
    public void toppingsCostForSmallSize() {
        // Arrange
        Chips chipsTest = new Chips("Lay's", "potatoe");

        // Act
        BigDecimal chipsTestCost = chipsTest.getCost();

        // Assert
        assertEquals(BigDecimal.valueOf(1.50), chipsTestCost);
    }
}