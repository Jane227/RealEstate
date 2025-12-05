package org.example;

/**
 * Interface defining the core operations for real estate properties.
 * Implementing classes must provide methods for price calculations,
 * discounts, and property metrics.
 */
public interface PropertyInterface {

    /**
     * Applies a discount to the property's price.
     * 
     * @param percent the discount percentage to apply
     */
    void makeDiscount(int percent);

    /**
     * Calculates and returns the total price of the property.
     * 
     * @return the total price as an integer
     */
    int getTotalPrice();

    /**
     * Calculates the average square meters per room.
     * 
     * @return the average square meters per room
     */
    double averageSqmPerRoom();

    /**
     * Returns a string representation of the property.
     * 
     * @return a string describing the property
     */
    String toString();
}

