import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AlcoholTestStudent {

    @Test
    public void testCalcPriceWeekend() {
        Size size = Size.MEDIUM;
        Alcohol alcohol = new Alcohol("Beer", size, true);

        double expectedPrice = alcohol.addSizePrice() + 0.6;
        assertEquals(expectedPrice, alcohol.calcPrice(), 0.001);
    }

    @Test
    public void testCalcPriceWeekday() {
        Size size = Size.MEDIUM;
        Alcohol alcohol = new Alcohol("Beer", size, false);

        double expectedPrice = alcohol.addSizePrice();
        assertEquals(expectedPrice, alcohol.calcPrice(), 0.001);
    }

    @Test
    public void testToString() {
        Size size = Size.MEDIUM;
        Alcohol alcohol = new Alcohol("Beer", size, true);

        String expectedString = "Beer (MEDIUM) Alcohol [weekend: true, price: " + (alcohol.addSizePrice() + 0.6) + "]";
        assertEquals(expectedString, alcohol.toString());
    }

    @Test
    public void testEquals() {
        Size size = Size.MEDIUM;
        Alcohol alcohol1 = new Alcohol("Beer", size, true);
        Alcohol alcohol2 = new Alcohol("Beer", size, true);
        Alcohol alcohol3 = new Alcohol("Wine", size, false);

        assertEquals(alcohol1, alcohol2); // Should be equal
        assertNotEquals(alcohol1, alcohol3); // Should not be equal
        assertNotEquals(alcohol1, null); // Should not be equal to null
        assertNotEquals(alcohol1, new Object()); // Should not be equal to a different object type
    }

    @Test
    public void testSettersAndGetters() {
        Size size = Size.MEDIUM;
        Alcohol alcohol = new Alcohol("Beer", size, false);

        assertFalse(alcohol.isWeekend());

        alcohol.setWeekend(true);
        assertTrue(alcohol.isWeekend());
    }
}
