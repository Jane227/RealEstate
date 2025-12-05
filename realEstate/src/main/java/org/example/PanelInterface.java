package org.example;

/**
 * Interface defining specific operations for Panel properties.
 * This interface extends the functionality for panel-type real estate.
 */
public interface PanelInterface {
    /**
     * Compares this panel's total price with another RealEstate property.
     * 
     * @param other the RealEstate property to compare with
     * @return true if both properties have the same total price, false otherwise
     */
    boolean hasSameAmount(RealEstate other);
    
    /**
     * Calculates the price per room for this panel.
     * 
     * @return the price per room as an integer
     */
    int roomprice();
}
