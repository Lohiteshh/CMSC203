public class Plot {
    private int x;
    private int y;
    private int width;
    private int depth;

    // Default constructor
    public Plot() {
        this.x = 0;
        this.y = 0;
        this.width = 1;
        this.depth = 1;
    }

    // Constructor with parameters
    public Plot(int x, int y, int width, int depth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.depth = depth;
    }

    // Copy constructor
    public Plot(Plot otherPlot) {
        this(otherPlot.x, otherPlot.y, otherPlot.width, otherPlot.depth);
    }

    // Getter for x
    public int getX() {
        return x;
    }

    // Setter for x
    public void setX(int x) {
        this.x = x;
    }

    // Getter for y
    public int getY() {
        return y;
    }

    // Setter for y
    public void setY(int y) {
        this.y = y;
    }

    // Getter for width
    public int getWidth() {
        return width;
    }

    // Setter for width
    public void setWidth(int width) {
        this.width = width;
    }

    // Getter for depth
    public int getDepth() {
        return depth;
    }

    // Setter for depth
    public void setDepth(int depth) {
        this.depth = depth;
    }

    // Method to determine if this plot encompasses another plot
    public boolean encompasses(Plot plot) {
        return this.x <= plot.x && this.y <= plot.y &&
               (this.x + this.width) >= (plot.x + plot.width) &&
               (this.y + this.depth) >= (plot.y + plot.depth);
    }

    // Method to determine if this plot overlaps with another plot
    public boolean overlaps(Plot plot) {
        return this.x < (plot.x + plot.width) && (this.x + this.width) > plot.x &&
               this.y < (plot.y + plot.depth) && (this.y + this.depth) > plot.y;
    }

    // toString method
    @Override
    public String toString() {
        return x + "," + y + "," + width + "," + depth;
    }
}
