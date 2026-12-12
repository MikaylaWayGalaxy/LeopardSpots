/* This is a way to pass a sprite's key information in one entity. (x, y, tag) */

package Data;

//***************************************************************************************************//
// Holds both the position and sprite tag of a sprite.												 //
// Last edited 11-11-25																				 //
//***************************************************************************************************//
public class spriteInfo
{
	//***********************************************************************************************//
	//                                           private fields                                      //
	//***********************************************************************************************//
	private Vector2D Point;					//2D lattice point representing position of sprite
	private String Tag;						//sprite tag



	//***********************************************************************************************//
	//                                            constructors                                       //
	//***********************************************************************************************//
	//takes in a Vector2D and a String
	public spriteInfo(Vector2D v2d, String tag)
	{
		Point = new Vector2D(v2d.getX(), v2d.getY());
		Tag = tag;
	}

	//copy constructor
	public spriteInfo(spriteInfo Copy)
	{
		Point = Copy.getCoords();
		Tag = Copy.getTag();
	}


	//***********************************************************************************************//
	//                                           public methods                                      //
	//***********************************************************************************************//
	public String getTag()
	{
		return Tag;
	}
	
	public Vector2D getCoords()
	{
		return new Vector2D(Point.getX(), Point.getY());		//returns a copy of Point so that if the user modifies it, this object is not affected
	}

	public void setTag(String newTag)
	{
		Tag = newTag;
	}

	//set the coordinates by passing a vector
	public void setCoords(Vector2D newV2D)
	{
		Point = new Vector2D(newV2D.getX(), newV2D.getY());
	}

	//set the coordinates by passing x and y
	public void setCoords(int x, int y)
	{
		Point.setX(x);
		Point.setY(y);
	}

	//adjust the position
	//relative assignment rather than absolute assignment
	public void adjustCoords(int x, int y)
	{
		Point.adjustX(x);
		Point.adjustY(y);
	}

	//adjust X
	//relative assignment rather than absolute assignment
	public void adjustX(int X)
	{
		Point.adjustX(X);
	}

	//adjust Y
	//relative assignment rather than absolute assignment
	public void adjustY(int Y)
	{
		Point.adjustY(Y);
	}

	//returns a string in format: [X, Y, TAG]
	public String toString()
	{
		return "[" + String.valueOf(Point.getX()) + ", " + String.valueOf(Point.getY()) + ", " + Tag + "]";
	}
}
