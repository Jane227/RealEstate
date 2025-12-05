package org.example;

import java.util.logging.Logger;

/**
 * Represents a Panel property, which is a specialized type of RealEstate.
 * Panel properties have additional attributes like floor level and insulation status,
 * which affect the total price calculation.
 */
public class Panel extends RealEstate implements PanelInterface {
    private static final Logger logger = Logger.getLogger(Panel.class.getName());
    
    private int floor;
    private boolean isInsulated;


    /**
     * Default constructor that initializes a Panel object with default values.
     * Calls the parent RealEstate constructor and sets floor to 0 and isInsulated to false.
     */
    public Panel() {
        super();
        logger.info("Creating Panel with default constructor");
        this.floor = 0;
        this.isInsulated = false;
        logger.info("Panel created with default values");
    }


    /**
     * Parameterized constructor to create a Panel object with specified values.
     * 
     * @param city the city where the property is located
     * @param price the price per square meter
     * @param sqm the total square meters of the property
     * @param numberOfRooms the number of rooms in the property
     * @param genre the genre/type of the property
     * @param floor the floor level of the panel (affects price calculation)
     * @param isInsulated whether the panel is insulated (affects price calculation)
     */
    public Panel(String city, double price, int sqm, double numberOfRooms, Genre genre, int floor, boolean isInsulated) {
        super(city, price, sqm, numberOfRooms, genre);
        logger.info("Creating Panel: floor=" + floor + ", insulated=" + isInsulated);
        this.floor = floor;
        this.isInsulated = isInsulated;
        logger.info("Panel successfully created");
    }


    /**
     * Gets the floor level of the panel.
     * 
     * @return the floor level
     */
    public int getFloor() {
        logger.info("Getting floor: " + floor);
        return floor;
    }

    /**
     * Sets the floor level of the panel.
     * 
     * @param floor the floor level to set
     */
    public void setFloor(int floor) {
        logger.info("Setting floor from " + this.floor + " to " + floor);
        this.floor = floor;
    }

    /**
     * Checks if the panel is insulated.
     * 
     * @return true if insulated, false otherwise
     */
    public boolean isInsulated() {
        logger.info("Getting insulated status: " + isInsulated);
        return isInsulated;
    }

    /**
     * Sets the insulation status of the panel.
     * 
     * @param insulated the insulation status to set
     */
    public void setInsulated(boolean insulated) {
        logger.info("Setting insulated from " + this.isInsulated + " to " + insulated);
        isInsulated = insulated;
    }

    /**
     * Calculates the total price of the panel property.
     * Applies city-based multipliers, floor-based multipliers, and insulation bonus.
     * Floor 0-2: +5%, Floor 10: -5%, Insulated: +5%
     * 
     * @return the total price as an integer
     */
    @Override
    public int getTotalPrice() {
        logger.info("Calculating total price for Panel in " + getCity() + ", floor " + floor + ", insulated: " + isInsulated);
        double total = getPrice() * getSqm();
        String city = getCity();
        if (city.equals("Budapest")) {
            total *= 1.30;
        } else if (city.equals("Debrecen")) {

            total *= 1.20;
        } else if (city.equals("Nyíregyháza")) {

            total *= 1.15;
        }

        if (this.floor >= 0 && this.floor <= 2) {
            total *= 1.05;
        } else if (this.floor == 10) {
            total *= 0.95;
        }

        if (this.isInsulated) {
            total *= 1.05;
        }
        logger.info("Panel total price calculated: " + (int) total);
        return (int) total;
    }

    /**
     * Returns a string representation of the Panel object including all properties
     * and calculated values.
     * 
     * @return a formatted string containing all panel information
     */
    @Override
    public String toString() {
        return "Panel [city=" + getCity() + ", price/ sqm=" + getPrice() + ", sqm=" + getSqm() +
                ", numberofRooms=" + getNumberOfRooms() + ", genre=" + getGenre() +
                ", floor=" + floor + ", isInsulated=" + isInsulated +
                ", totalPrice=" + getTotalPrice() + ", avgSqmPerRoom=" + averageSqmPerRoom() + "]";
    }

    /**
     * Compares the total price of this panel with another RealEstate property.
     * 
     * @param other the RealEstate property to compare with
     * @return true if both properties have the same total price, false otherwise
     */
    @Override
    public boolean hasSameAmount(RealEstate other) {
        logger.info("Comparing total prices: this=" + this.getTotalPrice() + ", other=" + other.getTotalPrice());
        boolean result = this.getTotalPrice() == other.getTotalPrice();
        logger.info("Same amount: " + result);
        return result;
    }

    /**
     * Calculates the price per room based on the base price (without city and floor modifiers).
     * 
     * @return the price per room as an integer, or 0 if there are no rooms
     */
    @Override
    public int roomprice() {
        logger.info("Calculating room price for Panel");
        if (getNumberOfRooms() == 0) {

            logger.info("No rooms, returning 0");
            return 0;
        }
        double totalWithoutModifiers = getPrice() * getSqm();

        int result = (int) (totalWithoutModifiers / getNumberOfRooms());
        logger.info("Room price calculated: " + result);
        return result;
    }
}
