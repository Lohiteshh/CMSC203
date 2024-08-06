public class Smoothie extends Beverage {
    private int numOfFruits;
    private boolean proteinPowder;
    private final double PROTEIN_COST = 1.5;
    private final double FRUIT_COST = 0.5;

    public Smoothie(String name, Size size, int numOfFruits, boolean proteinPowder) {
        super(name, Type.SMOOTHIE, size);
        this.numOfFruits = numOfFruits;
        this.proteinPowder = proteinPowder;
    }

    @Override
    public double calcPrice() {
        double price = addSizePrice();
        price += numOfFruits * FRUIT_COST;
        if (proteinPowder) {
            price += PROTEIN_COST;
        }
        return price;
    }

    @Override
    public String toString() {
        return super.toString() + " Smoothie [num of fruits: " + numOfFruits + ", protein powder: " + proteinPowder + ", price: " + calcPrice() + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Smoothie smoothie = (Smoothie) obj;
        return numOfFruits == smoothie.numOfFruits && proteinPowder == smoothie.proteinPowder;
    }

    // Getters and setters
    public int getNumOfFruits() {
        return numOfFruits;
    }

    public void setNumOfFruits(int numOfFruits) {
        this.numOfFruits = numOfFruits;
    }

    public boolean isProteinPowder() {
        return proteinPowder;
    }

    public void setProteinPowder(boolean proteinPowder) {
        this.proteinPowder = proteinPowder;
    }
}
