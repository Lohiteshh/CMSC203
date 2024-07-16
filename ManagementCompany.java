public class ManagementCompany {
    private String name;
    private String taxID;
    private double mgmFee;
    private Plot plot;
    private Property[] properties;
    private int propertyCount;

    public static final int MAX_PROPERTY = 5;
    public static final int MGMT_WIDTH = 10;
    public static final int MGMT_DEPTH = 10;

    // Default constructor
    public ManagementCompany() {
        this.name = "";
        this.taxID = "";
        this.mgmFee = 0;
        this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        this.properties = new Property[MAX_PROPERTY];
        this.propertyCount = 0;
    }

    // Constructor with name, taxID, mgmFee
    public ManagementCompany(String name, String taxID, double mgmFee) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFee = mgmFee;
        this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        this.properties = new Property[MAX_PROPERTY];
        this.propertyCount = 0;
    }

    // Constructor with all parameters
    public ManagementCompany(String name, String taxID, double mgmFee, int x, int y, int width, int depth) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFee = mgmFee;
        this.plot = new Plot(x, y, width, depth);
        this.properties = new Property[MAX_PROPERTY];
        this.propertyCount = 0;
    }

    // Copy constructor
    public ManagementCompany(ManagementCompany otherCompany) {
        this.name = otherCompany.name;
        this.taxID = otherCompany.taxID;
        this.mgmFee = otherCompany.mgmFee;
        this.plot = new Plot(otherCompany.plot);
        this.properties = new Property[MAX_PROPERTY];
        for (int i = 0; i < otherCompany.propertyCount; i++) {
            this.properties[i] = new Property(otherCompany.properties[i]);
        }
        this.propertyCount = otherCompany.propertyCount;
    }

    public int addProperty(Property property) {
        if (propertyCount >= MAX_PROPERTY) {
            return -1;
        }
        properties[propertyCount] = new Property(property);
        propertyCount++;
        return propertyCount - 1;
    }

    public int addProperty(String name, String city, double rent, String owner) {
        return addProperty(new Property(name, city, rent, owner));
    }

    public int addProperty(String name, String city, double rent, String owner, int x, int y, int width, int depth) {
        return addProperty(new Property(name, city, rent, owner, x, y, width, depth));
    }

    public Property getHighestRentPropperty() {
        double maxRent = 0;
        Property highestRentProperty = null;
        for (int i = 0; i < propertyCount; i++) {
            if (properties[i].getRentAmount() > maxRent) {
                maxRent = properties[i].getRentAmount();
                highestRentProperty = properties[i];
            }
        }
        return highestRentProperty;
    }

    public double getMgmFeePer() {
        return mgmFee;
    }

    public String getName() {
        return name;
    }

    public Plot getPlot() {
        return plot;
    }

    public Property[] getProperties() {
        Property[] propertiesCopy = new Property[propertyCount];
        for (int i = 0; i < propertyCount; i++) {
            propertiesCopy[i] = new Property(properties[i]);
        }
        return propertiesCopy;
    }

    public int getPropertiesCount() {
        return propertyCount;
    }

    public String getTaxID() {
        return taxID;
    }

    public double getTotalRent() {
        double totalRent = 0;
        for (int i = 0; i < propertyCount; i++) {
            totalRent += properties[i].getRentAmount();
        }
        return totalRent;
    }

    public boolean isMangementFeeValid() {
        return mgmFee >= 0 && mgmFee <= 100;
    }

    public boolean isPropertiesFull() {
        return propertyCount >= MAX_PROPERTY;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("List of the properties for ").append(name).append(", taxID: ").append(taxID).append("\n");
        sb.append("______________________________________________________\n");
        for (int i = 0; i < propertyCount; i++) {
            sb.append(properties[i].toString()).append("\n");
        }
        sb.append("______________________________________________________\n");
        sb.append("\n total management Fee: ").append(mgmFee * getTotalRent() / 100);
        return sb.toString();
    }
}
