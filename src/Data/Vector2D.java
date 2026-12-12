/* This class is used to give you a handy way to pass a pair of 2D coordinates as a single object. The behavior (methods) of the class should allow for robust options in the future. */

package Data;

//***************************************************************************************************//
// 2-dimensional vector containing integer components. Can be used to hold lattice points.			 //
// Last edited 11-6-25																				 //
//***************************************************************************************************//
public class Vector2D
{
	//***********************************************************************************************//
	//                                           private fields                                      //
	//***********************************************************************************************//
	private int X;								//X coordinate
	private int Y;								//Y coordinate



	//***********************************************************************************************//
	//                                            constructors                                       //
	//***********************************************************************************************//
	//takes in two integers holding X and Y and assigns them
	public Vector2D(int x, int y)
	{
		this.X = x;
		this.Y = y;
	}

	//copy constructor
	public Vector2D(Vector2D Copy)
	{
		X = Copy.getX();
		Y = Copy.getY();
	}



	//***********************************************************************************************//
	//                                           public methods                                      //
	//***********************************************************************************************//
	public int getX()
	{
		return X;
	}

	public int getY()
	{
		return Y;
	}
	
	public void setX(int newX)
	{
		X = newX;
	}
	
	public void setY(int newY)
	{
		Y = newY;
	}

	//adds input to X
	//backward adjustments can be made by passing a negative number as an adjustment
	public void adjustX(int adjustment)
	{
		X += adjustment;
	}

	//adds input to Y
	//backward adjustments can be made by passing a negative number as an adjustment
	public void adjustY(int adjustment)
	{
		Y += adjustment;
	}
}
//todo: add other vector functions (dot product, angle, etc)