/*
 * Class: CMSC203 21332
 * Instructor: Grigoriy Grinberg 
 * Description: This class represents test cases for a Plot object.
 * 
 * Due: 10/27/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ahnaf Ahmed
*/

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * This class represents test cases for a Plot object.
 * 
 * @author Ahnaf Ahmed
 * @version 10/27/2025
 * 
 */

class PlotTestStudent {

	Plot plot1;
	Plot plot2;
	Plot plot3 = new Plot(3, 3, 7, 7);
	Plot plot4;
	Plot plot5;
	Plot plot6;
	Plot plot7;
	
	@BeforeEach
	void setUp() throws Exception {
		plot1 = new Plot(2, 2, 6, 6);
		plot2 = new Plot(4, 2, 2, 6);
		plot5 = new Plot(3, 4, 4, 3);
		plot4 = new Plot(plot3);
		plot6 = new Plot(11,11,3,2);
		plot7 = new Plot(11,14,2,1);
	}

	@AfterEach
	void tearDown() throws Exception {
		plot1 = plot2 = plot3 = plot4 = plot5 = plot6 = plot7 = null;
	}

	@Test
	void testOverlaps1() {
		assertTrue(plot1.overlaps(plot5)); // plot5 is entirely inside plot1
	}

	@Test
	void testEncompasses1() {
		assertTrue(plot1.encompasses(plot5)); // plot5 is entirely inside plot1
	}

	@Test
	void testOverlaps2() {
		assertTrue(plot2.overlaps(plot5)); // the plots form a plus sign
	}

	@Test
	void testEncompasses2() {
		assertFalse(plot2.encompasses(plot5)); // the plots do not encompass 
	}
	
	@Test
	void testOverlaps3() {
		assertTrue(plot4.overlaps(plot1)); // the plots overlap
	}

	@Test
	void testEncompasses3() {
		assertFalse(plot4.encompasses(plot1)); // the plots do not encompass
	}
	
	@Test
	void testOverlaps4() {
		assertFalse(plot6.overlaps(plot7)); // the plots do not overlap
	}

	@Test
	void testEncompasses4() {
		assertFalse(plot7.encompasses(plot6)); // the plots do not encompass
	}
	
	@Test
	void testToString() {
		assertEquals("3,4,4,3",plot5.toString());
		assertEquals("4,2,2,6",plot2.toString());
	}
	

}
