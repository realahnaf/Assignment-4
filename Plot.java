/*
 * Class: CMSC203 21332
 * Instructor: Grigoriy Grinberg 
 * Description:
 * A plot object will have the (x, y) coordinate of its upper left corner
 * along with a width and depth. It has to be within the company plot and 
 * its area cannot overlap another plot object.
 * 
 * Due: 10/27/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ahnaf Ahmed
*/

/**
 * This class represents a plot object.
 * 
 * <p>
 * A plot object will have the (x, y) coordinate of its upper left corner
 * along with a width and depth. It has to be within the company plot and 
 * its area cannot overlap another plot object. 
 * </p>
 * 
 * @version 10/25/2025
 * @author Ahnaf Ahmed
 * */

public class Plot 
{
	/**
	 * The x value of the upper left corner.
	 * */
	private int x;
	/**
	 * The y value of the upper left corner.
	 * */
	private int y;
	/**
	 * The width from the x value. 
	 * */
	private int width;
	/**
	 * The depth from the y value.
	 * */
	private int depth;
	
	/**
	 * Creates a default Plot with an upper corner of coordinate (0, 0) 
	 * and a width and length of 1 unit. 
	 * */
	public Plot()
	{
		this.x = 0;
		this.y = 0;
		this.width = 1;
		this.depth = 1;
	}
	
	/**
	 * Creates a Plot from the given Plot field values.
	 * 
	 * @param x The x value of the upper left corner.
	 * @param y The y value of the upper left corner.
	 * @param width The width from the x value.
	 * @param depth The depth from the y value.
	 * */
	public Plot(int x, int y, int width, int depth)
	{
		this.x = x;
		this.y = y;
		this.width = width;
		this.depth = depth;
	}
	
	/**
	 * Creates a Plot by deep copying another Plot object.
	 * 
	 * @param plot Another Plot object.
	 * */
	public Plot(Plot plot)
	{
		this(plot.x, plot.y, plot.width, plot.depth);
	}
	
	/**
	 * Retrieves the x value of the upper left corner of the Plot.
	 * 
	 * @return The x value of the upper left corner of the Plot.
	 * */
	public int getX()
	{
		return this.x;
	}
	
	/**
	 * Sets the x value for the upper left corner of the Plot.
	 * 
	 * @param x The x value for the upper left corner of the Plot
	 * */
	public void setX(int x)
	{
		this.x = x;
	}
	
	/**
	 * Retrieves the y value of the upper left corner of the Plot.
	 * 
	 * @return The y value of the upper left corner of the Plot.
	 * */
	public int getY()
	{
		return this.y;
	}
	
	/**
	 * Sets the y value for the upper left corner of the Plot.
	 * 
	 * @param y The y value for the upper left corner of the Plot
	 * */
	public void setY(int y)
	{
		this.y = y;
	}
	
	/**
	 * Retrieves the width of the Plot.
	 * 
	 * @return The width of the Plot.
	 * */
	public int getWidth()
	{
		return this.width;
	}
	
	/**
	 * Sets the width for the Plot.
	 * 
	 * @param width The width for the Plot
	 * */
	public void setWidth(int width)
	{
		this.width = width;
	}
	
	/**
	 * Retrieves the depth of the Plot.
	 * 
	 * @return The depth of the Plot.
	 * */
	public int getDepth()
	{
		return this.depth;
	}
	
	/**
	 * Sets the depth for the Plot.
	 * 
	 * @param depth The depth for the Plot
	 * */
	public void setDepth(int depth)
	{
		this.depth = depth;
	}
	
	/**
	 * Checks if the area of two plots overlap with each other.
	 * 
	 * <p>
	 * Tests one by one for cases when the plots should not overlap each other:</br>
	 * 1. The other plot is entirely to the right of the plot.</br>
	 * 2. The other plot is entirely to the left of the plot.</br>
	 * 3. The other plot is entirely below the plot.</br>
	 * 4. The other plot is entirely above the plot.</br>
	 * </p>
	 * 
	 * @param otherPlot Another Plot.
	 * */	
	public boolean overlaps(Plot otherPlot)
	{
		int thisPlotRightSide = this.x + this.width;
		int thisPlotLowerSide = this.y + this.depth;
		int otherPlotRightSide = otherPlot.x + otherPlot.width;
		int otherPlotLowerSide = otherPlot.y + otherPlot.depth;
		
		if (otherPlot.x >= thisPlotRightSide)
			return false;
		
		else if (otherPlotRightSide <= this.x)
			return false;
		
		else if (otherPlot.y >= thisPlotLowerSide)
			return false;
		
		else if (otherPlotLowerSide <= this.y)
			return false;
		
		else
			return true; // The plots overlap
	}
	
	/**
	 * Checks if the Plot in the argument is encompassed by the Plot.
	 * 
	 * <p>
	 * Tests by checking if all of the corner points of the other Plot 
	 * lie between the X and Y range, inclusive, of this Plot.
	 * </p>
	 * 
	 * @param otherPlot Another Plot.
	 * */
	public boolean encompasses(Plot otherPlot)
	{
		int X = 0, Y = 1;
		int X_MAXLIMIT = this.x + this.width;
		int Y_MAXLIMIT = this.y + this.depth;
		
		int[][] otherPlotCorners = 
		{
			// Upper left corner (x, y).
			{otherPlot.x, otherPlot.y},
			// Upper right corner (x, y). 
			{otherPlot.x + otherPlot.width, otherPlot.y},
			// Lower left corner (x, y). 
			{otherPlot.x, otherPlot.y + otherPlot.depth},
			// Lower right corner (x, y).
			{otherPlot.x + otherPlot.width, otherPlot.y + otherPlot.depth}
		};
		
		for (int i = 0; i < otherPlotCorners.length; i++)
		{
			boolean xInsidePlot = otherPlotCorners[i][X] >= this.x && otherPlotCorners[i][X] <= X_MAXLIMIT;
			boolean yInsidePlot = otherPlotCorners[i][Y] >= this.y && otherPlotCorners[i][Y] <= Y_MAXLIMIT;
			
			if (!xInsidePlot || !yInsidePlot)
				return false;
		}
		
		return true;
	}
	
	/**
	 * Retrieves the state of the Plot object at any given moment.
	 * 
	 * @return [x],[y],[width],[depth]
	 * */
	public String toString()
	{
		return String.format("%d,%d,%d,%d", 
			   this.x, this.y, this.width, this.depth);
	}
}
