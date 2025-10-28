/*
 * Class: CMSC203 21332
 * Instructor: Grigoriy Grinberg 
 * Description: In addition to having a Plot, a Property has a name, a city location, 
 * an owner and a monthly rental.
 * 
 * Due: 10/27/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ahnaf Ahmed
*/

/**
 * This class represents a Property object.
 * 
 * <p>
 * In addition to having a Plot, a Property has a name, a city location, an owner and a monthly rental.
 * </p>
 * 
 * @version 10/25/2025
 * @author Ahnaf Ahmed
 * */

public final class Property
{
	/**
	 * Name of the property.
	 */
	private final String propertyName;
	/**
	 * Name of the city the property is located at.
	 */
	private final String city;
	/**
	 * Name of the owner of the property.
	 */
	private final String owner;
	/**
	 *Monthly rental amount of the property. 
	 */
	private final double rentalAmount;
	/**
	 *The plot of the property.
	 * */
	private final Plot plot;
	
	/**
	 * Creates a default Property using empty strings and a default Plot.
	 * */
	public Property()
	{
		this.propertyName = "";
		this.city = "";
		this.owner = "";
		this.rentalAmount = 0.0;
		this.plot = new Plot();
	}
	
	/**
	 * Creates a Property using the given Property fields value and a default Plot.
	 * 
	 * @param propertyName Name of the property.
	 * @param city Name of the city the property is located at.
	 * @param owner Name of the owner of the property.
	 * @param rentalAmount Monthly rental amount of the property. 
	 * */
	public Property(String propertyName, String city, double rentalAmount, String owner)
	{
		this.propertyName = propertyName;
		this.city = city;
		this.owner = owner;
		this.rentalAmount = rentalAmount;
		this.plot = new Plot();
	}
	
	/**
	 * Creates a Property and a plot for it using the given Property fields value.
	 * 
	 * @param propertyName Name of the property.
	 * @param city Name of the city the property is located at.
	 * @param owner Name of the owner of the property.
	 * @param rentalAmount Monthly rental amount of the property. 
	 * @param x The x value of the upper left corner of the property's plot.
	 * @param y The y value of the upper left corner of the property's plot.
	 * @param width The width of the property's plot.
	 * @param depth The depth of the property's plot.
	 * */
	public Property(String propertyName, String city, double rentalAmount, String owner,
				   int x, int y, int width, int depth)
	{
		this.propertyName = propertyName;
		this.city = city;
		this.owner = owner;
		this.rentalAmount = rentalAmount;
		this.plot = new Plot(x, y, width, depth);
	}
	
	/**
	 * Creates a Property by deep copying another Property object.
	 * 
	 * @param property Another property object.
	 * */
	public Property(Property property)
	{
		this.propertyName = property.propertyName;
		this.city = property.city;
		this.owner = property.owner;
		this.rentalAmount = property.rentalAmount;
		this.plot = new Plot(property.plot.getX(), property.plot.getY(),
							 property.plot.getWidth(), property.plot.getDepth());
	}
	
	/**
	 * Retrieves the name of the Property.
	 * 
	 * @return The name of the Property.
	 * */
	public String getPropertyName()
	{
		return this.propertyName;
	}
	
	/**
	 * Retrieves the name of the city the Property is located at.
	 * 
	 * @return The name of the city the Property is located at.
	 * */
	public String getCity()
	{
		return this.city;
	}
	
	/**
	 * Retrieves the name of the owner of the property.
	 * 
	 * @return The name of the owner of the property.
	 * */
	public String getOwner()
	{
		return this.owner;
	}
	
	/**
	 * Retrieves the monthly rental amount of the property.
	 * 
	 * @return The monthly rental amount of the property.
	 * */
	public double getRentAmount()
	{
		return this.rentalAmount;
	}
	
	/**
	 * Retrieves the plot of the property.
	 * 
	 * @return The plot of the property.
	 * */
	public Plot getPlot()
	{
		return new Plot(this.plot);
	}

	/**
	 * 
	 * Retrieves the state of the Property object at any given moment.
	 * 
	 * @return [property name],[city],[owner],[rental amount] 
	 * */
	public String toString()
	{
		return String.format("%s,%s,%s,%.1f",
			   this.propertyName, this.city, this.owner, this.rentalAmount);
	}



}
