package Data;

//***************************************************************************************************//
// Rectangular box that allows collision detection with other boxes.                                 //
// Last edited 12-4-25                                                                               //
//***************************************************************************************************//
public class CollisionBox extends Box
{
    //***********************************************************************************************//
    //                                          no new fields                                        //
    //***********************************************************************************************//



    //***********************************************************************************************//
    //                                            constructors                                       //
    //***********************************************************************************************//
    //standard constructor, takes in all fields
    public CollisionBox(Vector2D TopLeft, int Width, int Height)
    {
        super(TopLeft, Width, Height);
    }

    //alternate constructor, takes in X and Y for each side
    public CollisionBox(int Left, int Right, int Top, int Bottom)
    {
        super(Left, Right, Top, Bottom);
    }

    //copy constructor
    public CollisionBox(CollisionBox Copy)
    {
        super(Copy);
    }



    //***********************************************************************************************//
    //                                           public methods                                      //
    //***********************************************************************************************//
    //returns true if another box has collided with this box
    public boolean Collision(CollisionBox Box)
    {
        return (!(GetTop() > Box.GetBottom() || GetBottom() < Box.GetTop() || GetLeft() > Box.GetRight() || GetRight() < Box.GetLeft()));
    }

    //returns true if another box is completely enclosed by this box (includes border)
    public boolean Encloses(CollisionBox Box)
    {
        if (GetWidth() <= Box.GetWidth() || GetHeight() <= Box.GetHeight())   //if input is bigger, can't be enclosed
            return false;
        return (GetLeft() <= Box.GetLeft() && GetRight() >= Box.GetRight() && GetTop() <= Box.GetTop() && GetBottom() >= Box.GetBottom());
    }

    //returns true if a point is inside this box
    public boolean IsInside(Vector2D Point)
    {
        return (Point.getX() >= GetLeft() && Point.getX() <= GetRight() && Point.getY() >= GetTop() && Point.getY() <= GetBottom());
    }



    //***********************************************************************************************//
    //                                          static functions                                     //
    //***********************************************************************************************//
    //returns true if the 2 boxes are colliding
    public static boolean Collision(Box B1, Box B2)
    {
        return (!(B1.GetTop() > B2.GetBottom() || B1.GetBottom() < B2.GetTop() || B1.GetLeft() > B2.GetRight() || B1.GetRight() < B2.GetLeft()));
    }

    //returns true if a point is inside this box
    //static version allowing use for Box class
    public static boolean IsInside(Vector2D Point, Box B)
    {
        return (Point.getX() >= B.GetLeft() && Point.getX() <= B.GetRight() && Point.getY() >= B.GetTop() && Point.getY() <= B.GetBottom());
    }
}