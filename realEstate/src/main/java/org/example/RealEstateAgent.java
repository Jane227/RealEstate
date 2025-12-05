package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Scanner;
import java.util.TreeSet;

public class RealEstateAgent {

    private static TreeSet<RealEstate> properties = new TreeSet<>(new java.util.Comparator<RealEstate>() {
        public int compare(RealEstate a, RealEstate b) {
            return a.getTotalPrice() - b.getTotalPrice();
        }
    });

    public static void main(String[] args) {

        boolean success = readPropertiesFromFile();
        if (!success) {
            System.out.println("Failed to read properties. Exiting.");
            return;
        }


        double avgPricePerSqm = calculateAveragePricePerSqm();
        int cheapestPrice = properties.isEmpty() ? 0 : properties.first().getTotalPrice();
        double avgSqmPerRoomBudapest = findMostExpensiveBudapest();
        int totalPrice = calculateTotalPrice();
        double avgTotalPrice = calculateAverageTotalPrice();
        StringBuilder condoList = findCondosBelowAverage(avgTotalPrice);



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


        System.out.println(output.toString());


        try {
            FileWriter writer = new FileWriter("outputRealEstate.txt");
            writer.write(output.toString());
            writer.close();
            System.out.println("\nOutput written to outputRealEstate.txt");
        } catch (IOException e) {
            System.out.println("Error writing to outputRealEstate.txt: " + e.getMessage());
        }
    }


    private static boolean readPropertiesFromFile() {

        try {
            System.out.println(" Attempting to read realestates.");
            InputStream inputStream = RealEstateAgent.class.getClassLoader().getResourceAsStream("realestates.txt");
            if (inputStream == null) {
                System.out.println("File not found ");
                return false;
            }
            Scanner scanner = new Scanner(inputStream);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println("Processing line: " + line);

                String[] parts = line.split("#");
                System.out.println("Parsed parts: " + Arrays.toString(parts));

                if (parts.length < 6) {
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
                    if (genreStr.equals("FAMILYHOUSE")) {
                        genre = Genre.FAMILYHOUSE;
                    } else {
                        System.out.println("Unknown genre: " + genreStr + ", skipping line: " + line);
                        continue;
                    }
                }

                if (className.equals("REALESTATE")) {
                    properties.add(new RealEstate(city, price, sqm, numberOfRooms, genre));
                } else if (className.equals("PANEL")) {
                    if (parts.length < 8) {
                        System.out.println("Skipping invalid PANEL line (too few parts): " + line);
                        continue;
                    }
                    int floor = Integer.parseInt(parts[6]);
                    boolean isInsulated = parts[7].equals("yes");
                    properties.add(new Panel(city, price, sqm, numberOfRooms, genre, floor, isInsulated));
                }
            }
            scanner.close();
            System.out.println("Successfully loaded " + properties.size() + " properties");
            return true;
        } catch (Exception e) {
            System.out.println("Error reading realestates.txt: " + e.getMessage());
            return false;
        }
    }


    private static double calculateAveragePricePerSqm() {
        if (properties.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        int count = 0;
        for (RealEstate property : properties) {

            sum += property.getPrice();
            count++;
        }
        return sum / count;
    }


    private static int calculateTotalPrice() {
        int sum = 0;
        for (RealEstate property : properties) {

            sum += property.getTotalPrice();
        }
        return sum;
    }


    private static double calculateAverageTotalPrice() {
        if (properties.isEmpty()) {
            return 0.0;
        }
        int sum = 0;

        int count = 0;
        for (RealEstate property : properties) {
            sum += property.getTotalPrice();
            count++;
        }
        return (double) sum / count;
    }


    private static double findMostExpensiveBudapest() {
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
            return 0.0;
        }
        return mostExpensive.averageSqmPerRoom();
    }


    private static StringBuilder findCondosBelowAverage(double avgTotalPrice) {

        StringBuilder result = new StringBuilder();

        for (RealEstate property : properties) {
            if (property.getGenre() == Genre.CONDOMINIUM && property.getTotalPrice() <= avgTotalPrice) {
                result.append(property.toString()).append("\n");
            }
        }
        return result;
    }
}