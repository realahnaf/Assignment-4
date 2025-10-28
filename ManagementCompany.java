/*
 * Class: CMSC203 21332
 * Instructor: Grigoriy Grinberg 
 * Description:
 * A property management company object manages individual properties which 
 * will build to rent and charge a management fee as the percentage of the 
 * monthly rental amount. 
 * The properties cannot overlap each other, 
 * each property must be within the limits of the management company’s plot,
 * and the maximum number of properties handled by the company is 5. 
 * 
 * Due: 10/27/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ahnaf Ahmed
*/

/**
 * This class represents a Management Company object.
 * 
 * <p>
 * A property management company object manages individual properties which 
 * will build to rent and charge a management fee as the percentage of the 
 * monthly rental amount. 
 * The properties cannot overlap each other, 
 * each property must be within the limits of the management company’s plot,
 * and the maximum number of properties handled by the company is 5.  
 * </p>
 * 
 * @version 10/25/2025
 * @author Ahnaf Ahmed
 * */
public final class ManagementCompany 
{
	/**
	 * Name of the management company.
	 * */
	private String mgmtName;
	/**
	 * The management company's tax ID.
	 * */
	private String taxID;
	/**
	 * The management fee percentage charged for all properties under management.
	 * */
	private double mgmtFeePer;
	/**
	 * The width of the management company's plot.
	 * */
	private static final int MGMT_WIDTH = 10;
	/**
	 * The depth of the management company's plot.
	 * */
	private static final int MGMT_DEPTH = 10;
	/**
	 * The management company's plot.
	 * */
	private Plot mgmtPlot;
	/**
	 * The highest number of properties the company can manage.
	 * */
	private static final int MAX_PROPERTY = 5;
	/**
	 * An array of all the properties under management.
	 * */
	private Property[] properties;
	/**
	 * The number of properties under management.
	 * */
	private int numOfProperties;
	
	/**
	 * Creates a management company by setting default values to the company attributes. 
	 * */
	public ManagementCompany()
	{
		this.mgmtName = "";
		this.taxID = "";
		this.mgmtFeePer = 0.0;
		this.mgmtPlot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
		this.properties = new Property[MAX_PROPERTY];
		this.numOfProperties = 0;
	}
	
	/**
	 * Creates a management company by setting default values to the company attributes except
	 * for the given company name, tax ID and management fee percentage.
	 * 
	 *  @param mgmtName Management company's name.
	 *  @param taxID Management company's tax ID.
	 *  @param mgmtFeePer The charged management fee percentage.
	 * */
	public ManagementCompany(String mgmtName, String taxID, double mgmtFeePer)
	{
		this(mgmtName, taxID, mgmtFeePer, 0, 0, MGMT_WIDTH, MGMT_DEPTH);
	}
	
	/**
	 * Creates a management company by setting the given values to the company attributes.
	 * 
	 * @param mgmtName Management company's name.
	 * @param taxID Management company's tax ID.
	 * @param mgmtFeePer The charged management fee percentage.
	 * @param x The x value of the upper left corner of the company's plot.
	 * @param y The y value of the upper left corner of the company's plot.
	 * @param width The width of the company's plot.
	 * @param depth The depth of the company's plot.
	 * */
	public ManagementCompany(String mgmtName, String taxID, double mgmtFeePer, int x, int y, int width, int depth)
	{
		this.mgmtName = mgmtName;
		this.taxID = taxID;
		this.mgmtFeePer = mgmtFeePer;
		this.mgmtPlot = new Plot(x, y, width, depth);
		this.properties = new Property[MAX_PROPERTY];
		this.numOfProperties = 0;
	}
	
	/**
	 * Creates a management company from another company object.
	 * 
	 * @param otherCompany Another management company object.
	 * */
	public ManagementCompany(ManagementCompany otherCompany)
	{
		this.mgmtName = otherCompany.mgmtName;
		this.taxID = otherCompany.taxID;
		this.mgmtFeePer = otherCompany.mgmtFeePer;
		this.mgmtPlot = new Plot(otherCompany.mgmtPlot);
		this.properties = new Property[MAX_PROPERTY];
		this.numOfProperties = otherCompany.numOfProperties;
		
		for (int i = 0; i < this.numOfProperties; i++)
			this.properties[i] = new Property(otherCompany.properties[i]);
	}
	
	/**
	 * Retrieves the management company's name.
	 * 
	 * @return The management company's name.
	 * */
	public String getName()
	{
		return this.mgmtName;
	}
	
	/**
	 * Retrieves the management company's tax ID.
	 * 
	 * @return The management company's tax ID.
	 * */
	public String getTaxID()
	{
		return this.taxID;
	}
	
	/**
	 * Retrieves the management fee percentage charged for all properties under management.
	 * 
	 * @return The management fee percentage charged for all properties under management.
	 * */
	public double getMgmtFeePer()
	{
		return this.mgmtFeePer;
	}
	
	/**
	 * Retrieves the management company's plot object.
	 * 
	 * @return The management company's plot object.
	 * */
	public Plot getPlot()
	{
		return new Plot(this.mgmtPlot);
	}
	
	/**
	 * Retrieves information of all the properties under management.
	 * 
	 * @return An array of all the properties under management.
	 * */
	public Property[] getProperties()
	{
		Property[] propertiesValue = new Property[this.numOfProperties];
		
		for (int i = 0; i < this.numOfProperties; i++)
		{
			propertiesValue[i] = new Property(this.properties[i]);
		}
		
		return propertiesValue;
	}
	
	/**
	 * Retrieves the number of properties under management.
	 * 
	 * @return The number of properties under management.
	 * */
	public int getPropertiesCount()
	{
		return this.numOfProperties;
	}
	
	/**
	 * Adds a new property to the properties array after checking for the conditions below:</br>
	 * 1. The number of properties has not reached the maximum number of properties.</br>
	 * 2. The new property object is not null.</br>
	 * 3. The new property is encompassed by the company's plot.</br>
	 * 4. The new property doesn't overlap with any of the existing properties.</br>
	 * 
	 * @param name The name of the property. 
	 * @param city The city where the property id located at.
	 * @param owner The name of the property's owner.
	 * @param rent The rental amount for the property.
	 * 
	 * @return The index of the new property in the array if successful, 
         or a negative value indicating the error (-1 if array is full, -3 if not encompassed, -4 if overlaps).
	 * */
	public int addProperty(String name, String city, double rent, String owner)
	{
		// The company cannot build any more properties.
		if (this.numOfProperties == MAX_PROPERTY)
			return -1;
	
		Property newProperty = new Property(name, city, rent, owner);
		Plot newPlot = newProperty.getPlot(); // getPlot returns a deep copy.
	
		// Checks if the new property is within the company's plot.
		if (!this.mgmtPlot.encompasses(newPlot))
			return -3;
		
		// Checks if the new property overlaps any existing properties.
		for (int i = 0; i < this.numOfProperties; i++)
		{
			Plot existingPlot = this.properties[i].getPlot(); 
			
			if (newPlot.overlaps(existingPlot))
				return -4;
			
			existingPlot = null;
		}
		
		// The new property can be added successfully.
		this.numOfProperties++;
		int newPropertyIndex = this.numOfProperties - 1;
		this.properties[newPropertyIndex] = newProperty;
		
		return newPropertyIndex;
	}
	
	/**
	 * Adds a new property to the properties array after checking for the conditions below:</br>
	 * 1. The number of properties has not reached the maximum number of properties.</br>
	 * 2. The new property object is not null.</br>
	 * 3. The new property is encompassed by the company's plot.</br>
	 * 4. The new property doesn't overlap with any of the existing properties.</br>
	 * 
	 * @param name The name of the property. 
	 * @param city The city where the property id located at.
	 * @param owner The name of the property's owner.
	 * @param rent The rental amount for the property.
	 * @param x The x value of the upper left corner of the company's plot.
	 * @param y The y value of the upper left corner of the company's plot.
	 * @param width The width of the company's plot.
	 * @param depth The depth of the company's plot.
	 * 
	 * @return The index of the new property in the array if successful, 
         or a negative value indicating the error (-1 if array is full, -3 if not encompassed, -4 if overlaps).
	 * */
	public int addProperty(String name, String city, double rent, String owner, int x, int y, int width, int depth)
	{
		// The company cannot build any more properties.
		if (this.numOfProperties == MAX_PROPERTY)
			return -1;
	
		Property newProperty = new Property(name, city, rent, owner, x, y, width, depth);
		Plot newPlot = newProperty.getPlot(); // getPlot returns a deep copy.
	
		// Checks if the new property is within the company's plot.
		if (!this.mgmtPlot.encompasses(newPlot))
			return -3;
		
		// Checks if the new property overlaps any existing properties.
		for (int i = 0; i < this.numOfProperties; i++)
		{
			Plot existingPlot = this.properties[i].getPlot(); 
			
			if (newPlot.overlaps(existingPlot))
				return -4;
			
			existingPlot = null;
		}
		
		// The new property can be added successfully.
		this.numOfProperties++;
		int newPropertyIndex = this.numOfProperties - 1;
		this.properties[newPropertyIndex] = newProperty;
		
		return newPropertyIndex;
	}
	
	/**
	 * Adds a new property to the properties array after checking for the conditions below:</br>
	 * 1. The number of properties has not reached the maximum number of properties.</br>
	 * 2. The new property object is not null.</br>
	 * 3. The new property is encompassed by the company's plot.</br>
	 * 4. The new property doesn't overlap with any of the existing properties.</br>
	 * 
	 * @param newProperty New property's object.
	 * 
	 * @return The index of the new property in the array if successful, 
         or a negative value indicating the error (-1 if array is full, -3 if not encompassed, -4 if overlaps).
	 * */
	public int addProperty(Property newProperty)
	{
		// The company cannot build any more properties.
		if (this.numOfProperties == MAX_PROPERTY)
			return -1;
	
		// Checks if the given property object is null.
		else if (newProperty == null)
			return -2;
		
		Plot newPlot = newProperty.getPlot(); // getPlot returns a deep copy.
	
		// Checks if the new property is within the company's plot.
		if (!this.mgmtPlot.encompasses(newPlot))
			return -3;
		
		// Checks if the new property overlaps any existing properties.
		for (int i = 0; i < this.numOfProperties; i++)
		{
			Plot existingPlot = this.properties[i].getPlot(); 
			
			if (newPlot.overlaps(existingPlot))
				return -4;
			
			existingPlot = null;
		}
		
		// The new property can be added successfully.
		this.numOfProperties++;
		int newPropertyIndex = this.numOfProperties - 1;
		this.properties[newPropertyIndex] = new Property(newProperty);
		
		return newPropertyIndex;
	}
	
	/**
	 * Retrieves the total rental amount of all the properties under management.
	 * 
	 * @return The total rental amount of all the properties under management.
	 * */
	public double getTotalRent()
	{
		double totalRent = 0.0;
		
		for (int i = 0; i < this.numOfProperties; i++)
			totalRent += this.properties[i].getRentAmount();
		
		return totalRent;
	}
	
	/**
	 * Retrieves the index of the property with the most rental amount, assuming 
	 * every property has a different rental amount. 
	 * 
	 * @return The index of the property with the most rental amount.
	 * */
	public int getHighestRentPropertyIndex()
	{
		int highestRentIndex = 0;
		double highestRent = this.properties[0].getRentAmount();
		
		for (int i = 0; i < this.numOfProperties; i++)
		{
			if (this.properties[i].getRentAmount() > highestRent)
			{
				highestRent = this.properties[i].getRentAmount();
				highestRentIndex = i;
			}
		}
		
		return highestRentIndex;
	}
	
	/**
	 * Nullifies the last property in the list.
	 * */
	public void removeLastProperty()
	{
		if (this.numOfProperties > 0)
		{
			this.properties[this.numOfProperties - 1] = null;
			numOfProperties--;
		}
	}
	
	/**
	 * Checks if the number of properties has reached maximum number of properties.
	 * 
	 * @return True if the number of properties has reached maximum number of properties, false if not.
	 * */
	public boolean isPropertiesFull()
	{
		return this.numOfProperties == MAX_PROPERTY;	
	}
	
	/**
	 * Checks if the management fee is within 0 and 100.
	 * 
	 * @return True if the management fee is within 0 and 100, false if not.
	 * */
	public boolean isManagementFeeValid()
	{
		return this.mgmtFeePer >= 0 && this.mgmtFeePer <= 100;
	}
	
	/**
	 * Retrieves the state of the Management Company object at any given moment.
	 * 
	 * @return A formatted String containing the company's name, tax ID, 
	 * a list of all managed properties (including their individual details), 
	 * and the total calculated management fee.
	 * */
	public String toString()
	{
		String str = "List of the properties for " + this.mgmtName + ", taxID: " + this.taxID + "\n";
		
		str += "______________________________________________________\n";
		for (int i = 0; i < this.numOfProperties; i++)
			str += (this.properties[i] + "\n");
		str += "______________________________________________________\n";
		
		double managementFee = getTotalRent() * (this.mgmtFeePer / 100.0);
		str += String.format("\n total management Fee: %.2f", managementFee);
		
		return str;
	}
}
