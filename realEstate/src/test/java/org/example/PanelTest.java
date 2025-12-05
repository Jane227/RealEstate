package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PanelTest {
    
    private Panel panel;
    
    @BeforeEach
    void setUp() {
        panel = new Panel("Budapest", 1000.0, 100, 4.0, Genre.CONDOMINIUM, 5, true);
    }
    
    @Test
    void testDefaultConstructor() {
        Panel defaultPanel = new Panel();
        assertEquals("", defaultPanel.getCity());
        assertEquals(0.0, defaultPanel.getPrice());
        assertEquals(0, defaultPanel.getSqm());
        assertEquals(0.0, defaultPanel.getNumberOfRooms());
        assertEquals(Genre.FAMILYHOUSE, defaultPanel.getGenre());
        assertEquals(0, defaultPanel.getFloor());
        assertFalse(defaultPanel.isInsulated());
    }
    
    @Test
    void testParameterizedConstructor() {
        assertEquals("Budapest", panel.getCity());
        assertEquals(1000.0, panel.getPrice());
        assertEquals(100, panel.getSqm());
        assertEquals(4.0, panel.getNumberOfRooms());
        assertEquals(Genre.CONDOMINIUM, panel.getGenre());
        assertEquals(5, panel.getFloor());
        assertTrue(panel.isInsulated());
    }
    
    @Test
    void testGettersAndSetters() {
        panel.setFloor(8);
        assertEquals(8, panel.getFloor());
        
        panel.setInsulated(false);
        assertFalse(panel.isInsulated());
        
        panel.setInsulated(true);
        assertTrue(panel.isInsulated());
    }
    
    @Test
    void testGetTotalPriceBudapestFloor5Insulated() {
        // Base: 1000 * 100 = 100000
        // Budapest: 100000 * 1.30 = 130000
        // Floor 5: no modifier (not 0-2 or 10)
        // Insulated: 130000 * 1.05 = 136500
        assertEquals(136500, panel.getTotalPrice());
    }
    
    @Test
    void testGetTotalPriceFloor0To2() {
        Panel lowFloor = new Panel("Szeged", 1000.0, 100, 4.0, Genre.CONDOMINIUM, 1, false);
        // Base: 1000 * 100 = 100000
        // Szeged: no multiplier = 100000
        // Floor 1: 100000 * 1.05 = 105000
        // Not insulated: no modifier
        assertEquals(105000, lowFloor.getTotalPrice());
    }
    
    @Test
    void testGetTotalPriceFloor10() {
        Panel highFloor = new Panel("Debrecen", 1000.0, 100, 4.0, Genre.CONDOMINIUM, 10, false);
        // Base: 1000 * 100 = 100000
        // Debrecen: 100000 * 1.20 = 120000
        // Floor 10: 120000 * 0.95 = 114000
        // Not insulated: no modifier
        assertEquals(114000, highFloor.getTotalPrice());
    }
    
    @Test
    void testGetTotalPriceNyiregyhazaInsulated() {
        Panel nyPanel = new Panel("Nyíregyháza", 1000.0, 100, 4.0, Genre.CONDOMINIUM, 3, true);
        // Base: 1000 * 100 = 100000
        // Nyíregyháza: 100000 * 1.15 = 115000
        // Floor 3: no modifier
        // Insulated: 115000 * 1.05 = 120750
        assertEquals(120750, nyPanel.getTotalPrice());
    }
    
    @Test
    void testGetTotalPriceFloor0Insulated() {
        Panel groundFloor = new Panel("Budapest", 1000.0, 100, 4.0, Genre.CONDOMINIUM, 0, true);
        // Base: 1000 * 100 = 100000
        // Budapest: 100000 * 1.30 = 130000
        // Floor 0: 130000 * 1.05 = 136500
        // Insulated: 136500 * 1.05 = 143325
        assertEquals(143325, groundFloor.getTotalPrice());
    }
    
    @Test
    void testGetTotalPriceFloor10Insulated() {
        Panel topFloor = new Panel("Budapest", 1000.0, 100, 4.0, Genre.CONDOMINIUM, 10, true);
        // Base: 1000 * 100 = 100000
        // Budapest: 100000 * 1.30 = 130000
        // Floor 10: 130000 * 0.95 = 123500
        // Insulated: 123500 * 1.05 = 129675
        assertEquals(129675, topFloor.getTotalPrice());
    }
    
    @Test
    void testHasSameAmountTrue() {
        RealEstate other = new RealEstate("Test", 1365.0, 100, 4.0, Genre.FAMILYHOUSE);
        assertTrue(panel.hasSameAmount(other));
    }
    
    @Test
    void testHasSameAmountFalse() {
        RealEstate other = new RealEstate("Test", 500.0, 100, 4.0, Genre.FAMILYHOUSE);
        assertFalse(panel.hasSameAmount(other));
    }
    
    @Test
    void testRoomprice() {
        // Base price without modifiers: 1000 * 100 = 100000
        // Number of rooms: 4.0
        // Expected: 100000 / 4.0 = 25000
        assertEquals(25000, panel.roomprice());
    }
    
    @Test
    void testRoompriceZeroRooms() {
        Panel noRooms = new Panel("Budapest", 1000.0, 100, 0.0, Genre.CONDOMINIUM, 5, true);
        assertEquals(0, noRooms.roomprice());
    }
    
    @Test
    void testRoompriceWithDifferentRooms() {
        Panel twoRooms = new Panel("Szeged", 800.0, 60, 2.0, Genre.CONDOMINIUM, 3, false);
        // Base: 800 * 60 = 48000
        // Rooms: 2.0
        // Expected: 48000 / 2.0 = 24000
        assertEquals(24000, twoRooms.roomprice());
    }
    
    @Test
    void testToString() {
        String result = panel.toString();
        assertTrue(result.contains("Panel"));
        assertTrue(result.contains("city=Budapest"));
        assertTrue(result.contains("price/ sqm=1000.0"));
        assertTrue(result.contains("sqm=100"));
        assertTrue(result.contains("numberofRooms=4.0"));
        assertTrue(result.contains("genre=CONDOMINIUM"));
        assertTrue(result.contains("floor=5"));
        assertTrue(result.contains("isInsulated=true"));
        assertTrue(result.contains("totalPrice=136500"));
        assertTrue(result.contains("avgSqmPerRoom=25.0"));
    }
    
    @Test
    void testInheritedMethodsFromRealEstate() {
        // Test that Panel inherits methods from RealEstate
        assertEquals(25.0, panel.averageSqmPerRoom(), 0.001);
        
        panel.makeDiscount(10);
        assertEquals(900.0, panel.getPrice(), 0.001);
    }
    
    @Test
    void testPanelImplementsInterfaces() {
        // Verify Panel implements both interfaces
        assertTrue(panel instanceof PropertyInterface);
        assertTrue(panel instanceof PanelInterface);
        assertTrue(panel instanceof RealEstate);
    }
}
