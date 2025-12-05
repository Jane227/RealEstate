package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RealEstateTest {
    
    private RealEstate realEstate;
    
    @BeforeEach
    void setUp() {
        realEstate = new RealEstate("Budapest", 1000.0, 100, 4.0, Genre.FAMILYHOUSE);
    }
    
    @Test
    void testDefaultConstructor() {
        RealEstate defaultRealEstate = new RealEstate();
        assertEquals("", defaultRealEstate.getCity());
        assertEquals(0.0, defaultRealEstate.getPrice());
        assertEquals(0, defaultRealEstate.getSqm());
        assertEquals(0.0, defaultRealEstate.getNumberOfRooms());
        assertEquals(Genre.FAMILYHOUSE, defaultRealEstate.getGenre());
    }
    
    @Test
    void testParameterizedConstructor() {
        assertEquals("Budapest", realEstate.getCity());
        assertEquals(1000.0, realEstate.getPrice());
        assertEquals(100, realEstate.getSqm());
        assertEquals(4.0, realEstate.getNumberOfRooms());
        assertEquals(Genre.FAMILYHOUSE, realEstate.getGenre());
    }
    
    @Test
    void testGettersAndSetters() {
        realEstate.setCity("Debrecen");
        assertEquals("Debrecen", realEstate.getCity());
        
        realEstate.setPrice(800.0);
        assertEquals(800.0, realEstate.getPrice());
        
        realEstate.setSqm(120);
        assertEquals(120, realEstate.getSqm());
        
        realEstate.setNumberOfRooms(5.0);
        assertEquals(5.0, realEstate.getNumberOfRooms());
        
        realEstate.setGenre(Genre.CONDOMINIUM);
        assertEquals(Genre.CONDOMINIUM, realEstate.getGenre());
    }
    
    @Test
    void testMakeDiscountValid() {
        realEstate.makeDiscount(10);
        assertEquals(900.0, realEstate.getPrice(), 0.001);
    }
    
    @Test
    void testMakeDiscountFiftyPercent() {
        realEstate.makeDiscount(50);
        assertEquals(500.0, realEstate.getPrice(), 0.001);
    }
    
    @Test
    void testMakeDiscountInvalidNegative() {
        double originalPrice = realEstate.getPrice();
        realEstate.makeDiscount(-10);
        assertEquals(originalPrice, realEstate.getPrice());
    }
    
    @Test
    void testMakeDiscountInvalidOverHundred() {
        double originalPrice = realEstate.getPrice();
        realEstate.makeDiscount(150);
        assertEquals(originalPrice, realEstate.getPrice());
    }
    
    @Test
    void testMakeDiscountZero() {
        double originalPrice = realEstate.getPrice();
        realEstate.makeDiscount(0);
        assertEquals(originalPrice, realEstate.getPrice());
    }
    
    @Test
    void testGetTotalPriceBudapest() {
        // Price: 1000, sqm: 100, Budapest multiplier: 1.30
        // Expected: 1000 * 100 * 1.30 = 130000
        assertEquals(130000, realEstate.getTotalPrice());
    }
    
    @Test
    void testGetTotalPriceDebrecen() {
        RealEstate debrecen = new RealEstate("Debrecen", 1000.0, 100, 4.0, Genre.FAMILYHOUSE);
        // Price: 1000, sqm: 100, Debrecen multiplier: 1.20
        // Expected: 1000 * 100 * 1.20 = 120000
        assertEquals(120000, debrecen.getTotalPrice());
    }
    
    @Test
    void testGetTotalPriceNyiregyhaza() {
        RealEstate nyiregyhaza = new RealEstate("Nyíregyháza", 1000.0, 100, 4.0, Genre.FAMILYHOUSE);
        // Price: 1000, sqm: 100, Nyíregyháza multiplier: 1.15
        // Expected: 1000 * 100 * 1.15 = 115000
        assertEquals(115000, nyiregyhaza.getTotalPrice());
    }
    
    @Test
    void testGetTotalPriceOtherCity() {
        RealEstate other = new RealEstate("Szeged", 1000.0, 100, 4.0, Genre.FAMILYHOUSE);
        // Price: 1000, sqm: 100, no multiplier
        // Expected: 1000 * 100 = 100000
        assertEquals(100000, other.getTotalPrice());
    }
    
    @Test
    void testAverageSqmPerRoom() {
        // sqm: 100, rooms: 4.0
        // Expected: 100 / 4.0 = 25.0
        assertEquals(25.0, realEstate.averageSqmPerRoom(), 0.001);
    }
    
    @Test
    void testAverageSqmPerRoomZeroRooms() {
        RealEstate noRooms = new RealEstate("Budapest", 1000.0, 100, 0.0, Genre.FAMILYHOUSE);
        assertEquals(0.0, noRooms.averageSqmPerRoom());
    }
    
    @Test
    void testToString() {
        String expected = "RealEstate [city=Budapest, price / sqm=1000.0, sqm=100, " +
                "numberofRooms=4.0, genre=FAMILYHOUSE, totalPrice=130000, avgSqmPerRoom=25.0]";
        assertEquals(expected, realEstate.toString());
    }
    
    @Test
    void testAllGenres() {
        RealEstate farmProperty = new RealEstate("Szeged", 500.0, 200, 6.0, Genre.FARM);
        assertEquals(Genre.FARM, farmProperty.getGenre());
        
        RealEstate condoProperty = new RealEstate("Budapest", 800.0, 80, 3.0, Genre.CONDOMINIUM);
        assertEquals(Genre.CONDOMINIUM, condoProperty.getGenre());
    }
}
