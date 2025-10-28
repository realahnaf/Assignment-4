/*
 * Class: CMSC203 21332
 * Instructor: Grigoriy Grinberg 
 * Description: This class represents test cases for a Property object.
 * 
 * Due: 10/27/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ahnaf Ahmed
*/

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * This class represents test cases for a Property object.
 * 
 * @author Ahnaf Ahmed
 * @version 10/27/2025
 * 
 */

class PropertyTestStudent {

	Property property1;
	Property property2;
	Property property3 = new Property("Property DEF", "Dockville", 2450.0, "Bells Fargo Bank", 3,0,5,5);;
	Property property4;
	
	@BeforeEach
	void setUp() throws Exception {
		property1 = new Property("West Meadow Apartments", "Potomac", 3000.0, "James Apple");
		property2 = new Property("Property ABC", "Rockville", 2450.0, "Wells Fargo Bank", 2,1,5,5);
		property4 = new Property(property3);
	}

	@AfterEach
	void tearDown() throws Exception {
		property1 = null;
	}

	@Test
	void testGetPropertyName() {
		assertEquals("West Meadow Apartments", property1.getPropertyName());
	}

	@Test
	void testGetCity() {
		assertEquals("Potomac", property1.getCity());
	}

	@Test
	void testGetOwner() {
		assertEquals("James Apple", property1.getOwner());
		assertNotEquals("West Meadow Apartments", property1.getOwner());
		
		assertEquals("Bells Fargo Bank", property4.getOwner());
	}

	@Test
	void testGetRentAmount() {
		assertEquals(3000.0, property1.getRentAmount());
	}

	@Test
	void testGetPlot1() {
		assertEquals(0, property1.getPlot().getX());
		assertEquals(0, property1.getPlot().getY());
		assertEquals(1, property1.getPlot().getWidth());
		assertEquals(1, property1.getPlot().getDepth());
	}
	
	@Test
	void testGetPlot2() {
		assertEquals(2, property2.getPlot().getX());
		assertEquals(1, property2.getPlot().getY());
		assertEquals(5, property2.getPlot().getWidth());
		assertEquals(5, property2.getPlot().getDepth());
	}
	
	@Test
	void testGetPlot3() {
		assertEquals(3, property4.getPlot().getX());
		assertEquals(0, property4.getPlot().getY());
		assertEquals(5, property4.getPlot().getWidth());
		assertEquals(5, property4.getPlot().getDepth());
	}

	@Test
	void testToString() {
		assertNotEquals("Property ABC,Rockville,Wells Fargo Bank,2450.0",property1.toString());
		assertEquals("West Meadow Apartments,Potomac,James Apple,3000.0",property1.toString());
	}

}
