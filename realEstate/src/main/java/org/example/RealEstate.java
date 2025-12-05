package org.example;

import java.util.logging.Logger;

/**
 * Represents a real estate property with various attributes such as city, price, size, and genre.
 * This class implements the PropertyInterface and provides methods to calculate total price,
 * apply discounts, and compute average square meters per room.
 */
public class RealEstate implements PropertyInterface{
    private static final Logger logger = Logger.getLogger(RealEstate.class.getName());
    
    private String city;
    private double price;
    private int sqm;
    private double numberOfRooms;
    private Genre genre;


    /**
     * Default constructor that initializes a RealEstate object with default values.
     * City is set to empty string, price and numberOfRooms to 0.0, sqm to 0,
     * and genre to FAMILYHOUSE.
     */
    public RealEstate() {
        logger.info("Creating RealEstate with default constructor");
        this.city = "";

        this.price = 0.0;

        this.sqm = 0;

        this.numberOfRooms = 0.0;

        this.genre = Genre.FAMILYHOUSE;
        logger.info("RealEstate created with default values");
    }


    /**
     * Parameterized constructor to create a RealEstate object with specified values.
     * 
     * @param city the city where the property is located
     * @param price the price per square meter
     * @param sqm the total square meters of the property
     * @param numberOfRooms the number of rooms in the property
     * @param genre the genre/type of the property (FAMILYHOUSE, CONDOMINIUM, or FARM)
     */
    public RealEstate(String city, double price, int sqm, double numberOfRooms, Genre genre) {
        logger.info("Creating RealEstate: city=" + city + ", price=" + price + ", sqm=" + sqm + 
                    ", rooms=" + numberOfRooms + ", genre=" + genre);
        this.city = city;

        this.price = price;

        this.sqm = sqm;

        this.numberOfRooms = numberOfRooms;

        this.genre = genre;
        logger.info("RealEstate successfully created");
    }


    /**
     * Gets the city where the property is located.
     * 
     * @return the city name
     */
    public String getCity() {
        logger.info("Getting city: " + city);
        return city;
    }

    /**
     * Sets the city where the property is located.
     * 
     * @param city the city name to set
     */
    public void setCity(String city) {
        logger.info("Setting city from '" + this.city + "' to '" + city + "'");
        this.city = city;
    }

    /**
     * Gets the price per square meter of the property.
     * 
     * @return the price per square meter
     */
    public double getPrice() {
        logger.info("Getting price: " + price);
        return price;
    }

    /**
     * Sets the price per square meter of the property.
     * 
     * @param price the price per square meter to set
     */
    public void setPrice(double price) {
        logger.info("Setting price from " + this.price + " to " + price);
        this.price = price;
    }

    /**
     * Gets the total square meters of the property.
     * 
     * @return the square meters
     */
    public int getSqm() {
        logger.info("Getting sqm: " + sqm);
        return sqm;
    }

    /**
     * Sets the total square meters of the property.
     * 
     * @param sqm the square meters to set
     */
    public void setSqm(int sqm) {
        logger.info("Setting sqm from " + this.sqm + " to " + sqm);
        this.sqm = sqm;
    }

    /**
     * Gets the number of rooms in the property.
     * 
     * @return the number of rooms
     */
    public double getNumberOfRooms() {
        logger.info("Getting number of rooms: " + numberOfRooms);
        return numberOfRooms;
    }

    /**
     * Sets the number of rooms in the property.
     * 
     * @param numberOfRooms the number of rooms to set
     */
    public void setNumberOfRooms(double numberOfRooms) {
        logger.info("Setting number of rooms from " + this.numberOfRooms + " to " + numberOfRooms);
        this.numberOfRooms = numberOfRooms;
    }

    /**
     * Gets the genre/type of the property.
     * 
     * @return the property genre (FAMILYHOUSE, CONDOMINIUM, or FARM)
     */
    public Genre getGenre() {
        logger.info("Getting genre: " + genre);
        return genre;
    }

    /**
     * Sets the genre/type of the property.
     * 
     * @param genre the property genre to set
     */
    public void setGenre(Genre genre) {
        logger.info("Setting genre from " + this.genre + " to " + genre);
        this.genre = genre;
    }

    /**
     * Applies a discount to the property's price per square meter.
     * The discount is only applied if the percentage is between 1 and 100 (inclusive).
     * 
     * @param percent the discount percentage to apply (must be between 1 and 100)
     */
    @Override
    public void makeDiscount(int percent) {
        logger.info("Attempting to apply " + percent + "% discount to price " + this.price);
        if (percent > 0 && percent <= 100) {
            this.price = this.price * (1 - (percent / 100.0));
            logger.info("Discount applied successfully. New price: " + this.price);
        } else {
            logger.info("Discount not applied. Invalid percentage: " + percent);
        }
    }

    /**
     * Calculates the total price of the property based on price per square meter,
     * total square meters, and city-based multipliers.
     * Budapest: 1.30x, Debrecen: 1.20x, Nyíregyháza: 1.15x, Others: 1.0x
     * 
     * @return the total price as an integer
     */
    @Override
    public int getTotalPrice() {
        logger.info("Calculating total price for property in " + this.city);
        double total = this.price * this.sqm;
        if (this.city.equals("Budapest")) {
            total *= 1.30;
        } else if (this.city.equals("Debrecen")) {
            total *= 1.20;
        } else if (this.city.equals("Nyíregyháza")) {
            total *= 1.15;
        }
        logger.info("Total price calculated: " + (int) total);
        return (int) total;
    }

    /**
     * Calculates the average square meters per room.
     * 
     * @return the average square meters per room, or 0.0 if there are no rooms
     */
    @Override
    public double averageSqmPerRoom() {
        logger.info("Calculating average sqm per room: sqm=" + this.sqm + ", rooms=" + this.numberOfRooms);
        if (this.numberOfRooms == 0) {
            logger.info("No rooms, returning 0.0");
            return 0.0;
        }
        double average = this.sqm / this.numberOfRooms;
        logger.info("Average sqm per room: " + average);
        return average;
    }

    /**
     * Returns a string representation of the RealEstate object including all properties
     * and calculated values.
     * 
     * @return a formatted string containing all property information
     */
    @Override
    public String toString() {
        return "RealEstate [city=" + city + ", price / sqm=" + price + ", sqm=" + sqm +
                ", numberofRooms=" + numberOfRooms + ", genre=" + genre +
                ", totalPrice=" + getTotalPrice() + ", avgSqmPerRoom=" + averageSqmPerRoom() + "]";
    }
}
