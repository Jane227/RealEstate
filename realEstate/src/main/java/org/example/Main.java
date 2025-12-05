package org.example;

import java.util.logging.Logger;

/**
 * Main class for demonstrating the RealEstate and Panel classes.
 * This class creates sample instances and demonstrates their functionality.
 */
public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());
    
    /**
     * Main entry point for the demonstration application.
     * Creates sample RealEstate and Panel objects and demonstrates their methods.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize logging
        LoggerConfig.initializeLogging();
        
        logger.info("Starting Main demonstration application");
        
        logger.info("Creating RealEstate house in Budapest");
        RealEstate house = new RealEstate("Budapest", 100.0, 100, 3.0, Genre.FAMILYHOUSE);
        System.out.println(house);
        logger.info("Applying 10% discount to house");
        house.makeDiscount(10);
        System.out.println("After 10% discount: " + house);

        logger.info("Creating Panel apartment in Debrecen");
        Panel apartment = new Panel("Debrecen", 700.0, 80, 2.5, Genre.CONDOMINIUM, 1, true);
        System.out.println(apartment);
        logger.info("Calculating room price for apartment");
        System.out.println("Room price: " + apartment.roomprice());
        logger.info("Comparing prices between apartment and house");
        System.out.println("Same total price as house? " + apartment.hasSameAmount(house));
        
        logger.info("Main demonstration completed");
    }
}