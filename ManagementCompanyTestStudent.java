/*
 * Class: CMSC203 21332
 * Instructor: Grigoriy Grinberg 
 * Description: This class represents test cases for a ManagementCompany object.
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
* This class represents test cases for a ManagementCompany object.
* 
* @author Ahnaf Ahmed
* @version 10/27/2035
* 
*/

class ManagementCompanyTestStudent {

	Property sampleProperty;
	ManagementCompany managementCo;
	ManagementCompany managementCo2;
	
	Property p2;
	Property p3;
	Property p4;
	Property p5;
	Property p6;
	Property p7;
	Property p8;
	Property p9;
	
	@BeforeEach
	public void setUp() throws Exception {
		managementCo= new ManagementCompany("Railey", "555555555",6);
		managementCo2= new ManagementCompany("Railey", "555555555",101);
	}

	@AfterEach
	public void tearDown() throws Exception {
		managementCo = null;
		managementCo2 = null;
	}
//	
	@Test
	void testAddProperty() {
		//property has been successfully added to index 0
		sampleProperty = new Property ("Sunsational", "Beckman", 2613, "BillyBob Wilson",2,5,2,2);		 
		assertEquals(managementCo.addProperty(sampleProperty),0,0);	
		
		// a null property was added, so it should return -2
		assertEquals(managementCo.addProperty(p2),-2);
		
		// an overlapping property was added, so it should return -4
		p3 = new Property ("Punsational", "Reckman", 3613, "WillyBob Bilson",3,5,2,2);
		assertEquals(managementCo.addProperty(p3),-4);
		
		// This property can be successfully added, and should return its index of 1
		p4 = new Property ("Bunsational", "Leckman", 613, "LillyBob Lilson",7,5,2,2);
		assertEquals(managementCo.addProperty(p4),1);
		
		// This property is not encompassed by the company plot so should return -3
		p5 = new Property ("Runsational", "Peckman", 1613, "PillyBob Rilson",11,5,2,2);
		assertEquals(managementCo.addProperty(p5),-3);
		
		// This property can be successfully added, and should return its index of 2
		p6 = new Property ("Tunesational", "Heckman", 613.6, "TillyBob Tilson");
		assertEquals(managementCo.addProperty(p6),2);
		
		// This property can be successfully added, and should return its index of 3
		p7 = new Property ("Tunesational", "Heckman", 1613, "TillyBob Tilson",3,7,2,2);
		assertEquals(managementCo.addProperty(p7),3);
		
		// This property can be successfully added, and should return its index of 4
		p8 = new Property ("Tunesational", "Heckman", 713, "TillyBob Tilson",9,9,1,1);
		assertEquals(managementCo.addProperty(p8),4);
		
		// Maximum number of properties has been reached, so should return -1
		p9 = new Property ("Tunesational", "Heckman", 613, "TillyBob Tilson",2,2,1,1);
		assertEquals(managementCo.addProperty(p9),-1);
	}


	@Test
	void testGetTotalRent() {
		
		sampleProperty = new Property ("Sunsational", "Beckman", 2613, "BillyBob Wilson",2,5,2,2);		 
		managementCo.addProperty(sampleProperty);
		
		p4 = new Property ("Bunsational", "Leckman", 613, "LillyBob Lilson",7,5,2,2);
		managementCo.addProperty(p4);
		
		p6 = new Property ("Tunesational", "Heckman", 613.6, "TillyBob Tilson");
		managementCo.addProperty(p6);
				
		p7 = new Property ("Tunesational", "Heckman", 1613, "TillyBob Tilson",3,7,2,2);
		managementCo.addProperty(p7);
				
		p8 = new Property ("Tunesational", "Heckman", 713, "TillyBob Tilson",9,9,1,1);
		managementCo.addProperty(p8);
		
		assertEquals(managementCo.getTotalRent(), 6165.6);
	}

	@Test
	void testGetHighestRentPropertyIndex() {
		sampleProperty = new Property ("Sunsational", "Beckman", 2613, "BillyBob Wilson",2,5,2,2);		 
		managementCo.addProperty(sampleProperty);
		
		p4 = new Property ("Bunsational", "Leckman", 613, "LillyBob Lilson",7,5,2,2);
		managementCo.addProperty(p4);
		
		p6 = new Property ("Tunesational", "Heckman", 613.6, "TillyBob Tilson");
		managementCo.addProperty(p6);
				
		p7 = new Property ("Tunesational", "Heckman", 4613, "TillyBob Tilson",3,7,2,2);
		managementCo.addProperty(p7);
				
		p8 = new Property ("Tunesational", "Heckman", 3713, "TillyBob Tilson",9,9,1,1);
		managementCo.addProperty(p8);
		
		assertEquals(managementCo.getHighestRentPropertyIndex(), 3);
	}

	@Test
	void testRemoveLastProperty() {
		p4 = new Property ("Bunsational", "Leckman", 613, "LillyBob Lilson",7,5,2,2);
		managementCo.addProperty(p4);
		
		p6 = new Property ("Tunesational", "Heckman", 613.6, "TillyBob Tilson");
		managementCo.addProperty(p6);
		
		p7 = new Property ("Tunesational", "Heckman", 4613, "TillyBob Tilson",3,7,2,2);
		managementCo.addProperty(p7);
		
		managementCo.removeLastProperty();
		
		assertEquals(managementCo.getPropertiesCount(), 2);
	}

	@Test
	void testIsPropertiesFull() {
		
		p4 = new Property ("Bunsational", "Leckman", 613, "LillyBob Lilson",7,5,2,2);
		managementCo.addProperty(p4);
		
		p6 = new Property ("Tunesational", "Heckman", 613.6, "TillyBob Tilson");
		managementCo.addProperty(p6);
				
		p7 = new Property ("Tunesational", "Heckman", 4613, "TillyBob Tilson",3,7,2,2);
		managementCo.addProperty(p7);
				
		p8 = new Property ("Tunesational", "Heckman", 3713, "TillyBob Tilson",9,9,1,1);
		managementCo.addProperty(p8);
		
		assertFalse(managementCo.isPropertiesFull());
	}

	@Test
	void testIsManagementFeeValid() {
		assertTrue(managementCo.isManagementFeeValid());
		assertFalse(managementCo2.isManagementFeeValid());
	}

	@Test
	void testToString() {
		p4 = new Property ("Bunsational", "Leckman", 613, "LillyBob Lilson",7,5,2,2);
		managementCo.addProperty(p4);
		
		p6 = new Property ("Tunesational", "Heckman", 613.6, "TillyBob Tilson");
		managementCo.addProperty(p6);
		
		p7 = new Property ("Tunesational", "Heckman", 4613, "TillyBob Tilson",3,7,2,2);
		managementCo.addProperty(p7);
		
		String expectedString = "List of the properties for Railey, taxID: 555555555\n"
				+ "______________________________________________________\n"
				+ "Bunsational,Leckman,LillyBob Lilson,613.0\n"
				+ "Tunesational,Heckman,TillyBob Tilson,613.6\n"
				+ "Tunesational,Heckman,TillyBob Tilson,4613.0\n"
				+ "______________________________________________________\n"
				+"\n"
				+ " total management Fee: 350.38";
		System.out.println(expectedString);
		System.out.println(managementCo.toString());
		assertEquals(expectedString, managementCo.toString());
	}

}
