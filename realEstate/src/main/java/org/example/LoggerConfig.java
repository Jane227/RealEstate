package org.example;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Utility class for configuring logging for the RealEstate application.
 * Sets up file-based logging to realEstateApp.log.
 */
public class LoggerConfig {
    
    private static boolean initialized = false;
    
    /**
     * Initializes the logging configuration for the application.
     * Configures a FileHandler to write logs to realEstateApp.log.
     * This method is idempotent - calling it multiple times has no additional effect.
     */
    public static void initializeLogging() {
        if (initialized) {
            return;
        }
        
        try {
            // Get the root logger
            Logger rootLogger = Logger.getLogger("");
            
            // Create file handler for realEstateApp.log
            FileHandler fileHandler = new FileHandler("realEstateApp.log", true);
            fileHandler.setLevel(Level.ALL);
            fileHandler.setFormatter(new SimpleFormatter());
            
            // Add file handler to root logger
            rootLogger.addHandler(fileHandler);
            
            // Set level for org.example package
            Logger appLogger = Logger.getLogger("org.example");
            appLogger.setLevel(Level.INFO);
            
            initialized = true;
            appLogger.info("Logging initialized - output to realEstateApp.log");
            
        } catch (IOException e) {
            System.err.println("Failed to initialize logging: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
