/**
 * This class calculates holiday bonuses.
 */
public class HolidayBonus {

    // Constants for bonus amounts
    private static final double HIGH_BONUS = 5000.0;
    private static final double LOW_BONUS = 1000.0;
    private static final double OTHER_BONUS = 2000.0;

    /**
     * Calculates the bonus for each store and organizes them in an array.
     * @param data A two-dimensional ragged array of doubles representing sales data.
     * @return An array of doubles representing the holiday bonuses for each store.
     */
    public static double[] calculateHolidayBonus(double[][] data) {
        double[] bonuses = new double[data.length];

        for (int storeIndex = 0; storeIndex < data.length; storeIndex++) {
            bonuses[storeIndex] = 0;

            for (int categoryIndex = 0; categoryIndex < data[storeIndex].length; categoryIndex++) {
                // Determine the index of the store with the lowest and highest sales in the current category (column)
                int highestIndex = TwoDimRaggedArrayUtility.getHighestInColumnIndex(data, categoryIndex);
                int lowestIndex = TwoDimRaggedArrayUtility.getLowestInColumnIndex(data, categoryIndex);

                if (data[storeIndex][categoryIndex] > 0) {
                    // If this store has the highest sales in this category, add the high bonus
                    if (storeIndex == highestIndex) {
                        bonuses[storeIndex] += HIGH_BONUS;
                    }
                    // If this store has the lowest sales in this category, add the low bonus
                    else if (storeIndex == lowestIndex) {
                        bonuses[storeIndex] += LOW_BONUS;
                    }
                    // For all other stores with positive sales, add the other bonus
                    else {
                        bonuses[storeIndex] += OTHER_BONUS;
                    }
                }
            }
        }

        return bonuses;
    }

    /**
     * Calculates the total amount of bonuses for the stores.
     * @param data A two-dimensional ragged array of doubles representing sales data.
     * @return The total of all holiday bonuses for the district.
     */
    public static double calculateTotalHolidayBonus(double[][] data) {
        double[] bonuses = calculateHolidayBonus(data);
        double totalBonus = 0;

        for (double bonus : bonuses) {
            totalBonus += bonus;
        }

        return totalBonus;
    }
}
