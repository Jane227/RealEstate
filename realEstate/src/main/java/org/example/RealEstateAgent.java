package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Scanner;
import java.util.TreeSet;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * RealEstateAgent manages a collection of real estate properties.
 * It reads property data from a file, performs various calculations,
 * and generates statistical reports.
 */
public class RealEstateAgent {

    private static final Logger logger = Logger.getLogger(RealEstateAgent.class.getName());

    private static TreeSet<RealEstate> properties = new TreeSet<>(new java.util.Comparator<RealEstate>() {
        public int compare(RealEstate a, RealEstate b) {
            return a.getTotalPrice() - b.getTotalPrice();
        }
    });

    /**
     * Main entry point of the RealEstateAgent application.
     * Reads properties from file, calculates statistics, and writes output.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize logging
        LoggerConfig.initializeLogging();
        
        logger.info("Starting RealEstateAgent application");

        boolean success = readPropertiesFromFile();
        if (!success) {
            logger.severe("Failed to read properties. Exiting application.");
            System.out.println("Failed to read properties. Exiting.");
            return;
        }

        logger.info("Starting calculations");


        double avgPricePerSqm = calculateAveragePricePerSqm();
        int cheapestPrice = properties.isEmpty() ? 0 : properties.first().getTotalPrice();
        double avgSqmPerRoomBudapest = findMostExpensiveBudapest();
        int totalPrice = calculateTotalPrice();
        double avgTotalPrice = calculateAverageTotalPrice();
        StringBuilder condoList = findCondosBelowAverage(avgTotalPrice);

        logger.info("All calculations completed successfully");



        StringBuilder output = new StringBuilder();
        output.append("Average square meter price of real estate: ");
        output.append(String.format("%.2f\n", avgPricePerSqm));
        output.append("Price of the cheapest property: ");
        output.append(cheapestPrice).append("\n");
        output.append("Average sqm per room of the most expensive apartment in Budapest: ");
        output.append(String.format("%.2f\n", avgSqmPerRoomBudapest));
        output.append("Total price of the properties: ");
        output.append(totalPrice).append("\n");
        output.append("Condominium properties with total price not exceeding average price:\n");
        output.append(condoList);
        output.append("Average square meter price of real estate: ");
        output.append(String.format("%.2f\n", avgPricePerSqm));
        output.append("Total price of the properties: ");
        output.append(totalPrice).append("\n");

        logger.info("Output formatted successfully");


        System.out.println(output.toString());

        logger.info("Writing output to file");


        try {
            FileWriter writer = new FileWriter("outputRealEstate.txt");
            writer.write(output.toString());
            writer.close();
            logger.info("Output successfully written to outputRealEstate.txt");
            System.out.println("\nOutput written to outputRealEstate.txt");
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error writing to outputRealEstate.txt", e);
            System.out.println("Error writing to outputRealEstate.txt: " + e.getMessage());
        }
        
        logger.info("RealEstateAgent application completed");
    }


    /**
     * Reads real estate properties from the realestates.txt file.
     * Parses each line and creates RealEstate or Panel objects accordingly.
     * 
     * @return true if file was read successfully, false otherwise
     */
    private static boolean readPropertiesFromFile() {
        logger.info("Reading properties from file");

        try {
            System.out.println(" Attempting to read realestates.");
            logger.info("Opening realestates.txt file");
            InputStream inputStream = RealEstateAgent.class.getClassLoader().getResourceAsStream("realestates.txt");
            if (inputStream == null) {
                logger.severe("File realestates.txt not found in resources");
                System.out.println("File not found ");
                return false;
            }
            Scanner scanner = new Scanner(inputStream);
            logger.info("File opened successfully, starting to parse lines");
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println("Processing line: " + line);

                String[] parts = line.split("#");
                System.out.println("Parsed parts: " + Arrays.toString(parts));

                if (parts.length < 6) {
                    logger.warning("Skipping invalid line (too few parts): " + line);
                    System.out.println("Skipping invalid line (too few parts): " + line);
                    continue;
                }
                String className = parts[0];
                String city = parts[1];
                double price = Double.parseDouble(parts[2]);
                int sqm = Integer.parseInt(parts[3]);
                double numberOfRooms = Double.parseDouble(parts[4]);
                String genreStr = parts[5];
                Genre genre;
                try {
                    genre = Genre.valueOf(genreStr);
                } catch (IllegalArgumentException e) {
                    logger.log(Level.WARNING, "Invalid genre encountered: " + genreStr, e);
                    if (genreStr.equals("FAMILYHOUSE")) {
                        genre = Genre.FAMILYHOUSE;
                    } else {
                        logger.warning("Unknown genre: " + genreStr + ", skipping line: " + line);
                        System.out.println("Unknown genre: " + genreStr + ", skipping line: " + line);
                        continue;
                    }
                }

                if (className.equals("REALESTATE")) {
                    logger.info("Adding RealEstate property: " + city);
                    properties.add(new RealEstate(city, price, sqm, numberOfRooms, genre));
                } else if (className.equals("PANEL")) {
                    if (parts.length < 8) {
                        logger.warning("Skipping invalid PANEL line (too few parts): " + line);
                        System.out.println("Skipping invalid PANEL line (too few parts): " + line);
                        continue;
                    }
                    int floor = Integer.parseInt(parts[6]);
                    boolean isInsulated = parts[7].equals("yes");
                    logger.info("Adding Panel property: " + city + ", floor " + floor);
                    properties.add(new Panel(city, price, sqm, numberOfRooms, genre, floor, isInsulated));
                }
            }
            scanner.close();
            logger.info("Successfully loaded " + properties.size() + " properties");
            System.out.println("Successfully loaded " + properties.size() + " properties");
            return true;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error reading realestates.txt", e);
            System.out.println("Error reading realestates.txt: " + e.getMessage());
            return false;
        }
    }


    /**
     * Calculates the average price per square meter across all properties.
     * 
     * @return the average price per square meter, or 0.0 if no properties exist
     */
    private static double calculateAveragePricePerSqm() {
        logger.info("Calculating average price per square meter");
        if (properties.isEmpty()) {
            logger.info("No properties found, returning 0.0");
            return 0.0;
        }
        double sum = 0.0;
        int count = 0;
        for (RealEstate property : properties) {

            sum += property.getPrice();
            count++;
        }
        double average = sum / count;
        logger.info("Average price per sqm calculated: " + average);
        return average;
    }


    /**
     * Calculates the total price of all properties combined.
     * 
     * @return the sum of all property total prices
     */
    private static int calculateTotalPrice() {
        logger.info("Calculating total price of all properties");
        int sum = 0;
        for (RealEstate property : properties) {

            sum += property.getTotalPrice();
        }
        logger.info("Total price calculated: " + sum);
        return sum;
    }


    /**
     * Calculates the average total price across all properties.
     * 
     * @return the average total price, or 0.0 if no properties exist
     */
    private static double calculateAverageTotalPrice() {
        logger.info("Calculating average total price");
        if (properties.isEmpty()) {
            logger.info("No properties found, returning 0.0");
            return 0.0;
        }
        int sum = 0;

        int count = 0;
        for (RealEstate property : properties) {
            sum += property.getTotalPrice();
            count++;
        }
        double average = (double) sum / count;
        logger.info("Average total price calculated: " + average);
        return average;
    }


    /**
     * Finds the most expensive Budapest condominium and returns its average sqm per room.
     * 
     * @return the average square meters per room of the most expensive Budapest condominium,
     *         or 0.0 if no such property exists
     */
    private static double findMostExpensiveBudapest() {
        logger.info("Finding most expensive Budapest condominium");
        RealEstate mostExpensive = null;
        int maxPrice = -1;

        for (RealEstate property : properties) {

            if (property.getCity().equals("Budapest") && property.getGenre() == Genre.CONDOMINIUM) {
                int price = property.getTotalPrice();
                if (price > maxPrice) {
                    maxPrice = price;
                    mostExpensive = property;
                }
            }
        }
        if (mostExpensive == null) {
            logger.info("No Budapest condominium found, returning 0.0");
            return 0.0;
        }
        double avgSqmPerRoom = mostExpensive.averageSqmPerRoom();
        logger.info("Most expensive Budapest condo avg sqm per room: " + avgSqmPerRoom);
        return avgSqmPerRoom;
    }


    /**
     * Finds all condominium properties with total price not exceeding the average total price.
     * 
     * @param avgTotalPrice the average total price to compare against
     * @return a StringBuilder containing the string representation of matching condominiums
     */
    private static StringBuilder findCondosBelowAverage(double avgTotalPrice) {
        logger.info("Finding condominiums below average price: " + avgTotalPrice);

        StringBuilder result = new StringBuilder();

        for (RealEstate property : properties) {
            if (property.getGenre() == Genre.CONDOMINIUM && property.getTotalPrice() <= avgTotalPrice) {
                result.append(property.toString()).append("\n");
            }
        }
        logger.info("Found condominiums below average");
        return result;
    }
}