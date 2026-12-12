package Data;

//***************************************************************************************************//
// Generic rectangular box. Includes functions to get the corners or sides.                          //
// Last edited 12-4-25                                                                               //
//***************************************************************************************************//
public class Box
{
    //***********************************************************************************************//
    //                                           private fields                                      //
    //***********************************************************************************************//
    private Vector2D TopLeft;                   //top left point of box
    private int Width;                          //horizontal width of box
    private int Height;                         //vertical height of box



    //***********************************************************************************************//
    //                                            constructors                                       //
    //***********************************************************************************************//
    //standard constructor, takes in all fields
    public Box(Vector2D TopLeft, int Width, int Height)
    {
        this.TopLeft = new Vector2D(TopLeft);
        this.Width = Math.max(Width, 1);
        this.Height = Math.max(Height, 1);
    }

    //alternate constructor, takes in x and y for all sides
    public Box(int Left, int Right, int Top, int Bottom)
    {
        TopLeft = new Vector2D(Left, Top);
        Width = Right - Left + 1;
        Height = Bottom - Top + 1;
    }

    //copy constructor
    public Box(Box Copy)
    {
        TopLeft = Copy.GetTopLeft();
        Width = Copy.GetWidth();
        Height = Copy.GetHeight();
    }



    //***********************************************************************************************//
    //                                           public methods                                      //
    //***********************************************************************************************//
    //returns vector containing position of top left point
    public Vector2D GetTopLeft()
    {
        return new Vector2D(TopLeft);
    }

    //returns vector containing position of top right point
    public Vector2D GetTopRight()
    {
        Vector2D TopRight = new Vector2D(TopLeft);
        TopRight.adjustX(Width - 1);
        return TopRight;
    }

    //returns vector containing position of bottom left point
    public Vector2D GetBottomLeft()
    {
        Vector2D BottomLeft = new Vector2D(TopLeft);
        BottomLeft.adjustY(Height - 1);
        return BottomLeft;
    }

    //returns vector containing position of bottom right point
    public Vector2D GetBottomRight()
    {
        Vector2D BottomRight = new Vector2D(TopLeft);
        BottomRight.adjustX(Width - 1);
        BottomRight.adjustY(Height - 1);
        return BottomRight;
    }

    //returns width of box
    public int GetWidth()
    {
        return Width;
    }

    //returns height of box
    public int GetHeight()
    {
        return Height;
    }

    //returns the X coord of the left side of the box
    public int GetLeft()
    {
        return TopLeft.getX();
    }

    //returns the X coord of the right side of the box
    public int GetRight()
    {
        return TopLeft.getX() + Width - 1;
    }

    //returns the Y coord of the top of the box
    public int GetTop()
    {
        return TopLeft.getY();
    }

    //returns the Y coord of the bottom of the box
    public int GetBottom()
    {
        return TopLeft.getY() + Height - 1;
    }

    //moves the top left position to a new point
    public void SetTopLeft(Vector2D NewPos)
    {
        TopLeft = new Vector2D(NewPos);
    }

    //moves the top left position to a new point
    public void SetTopLeft(int X, int Y)
    {
        TopLeft.setX(X);
        TopLeft.setY(Y);
    }

    //adjusts the top left position by X and Y
    public void AdjustTopLeft(int X, int Y)
    {
        TopLeft.adjustX(X);
        TopLeft.adjustY(Y);
    }

    //adjusts the top left position horizontally by X
    public void AdjustX(int X)
    {
        TopLeft.adjustX(X);
    }

    //adjusts the top left position vertically by Y
    public void AdjustY(int Y)
    {
        TopLeft.adjustY(Y);
    }

    //resizes width
    public void SetWidth(int Width)
    {
        this.Width = Math.max(Width, 1);
    }

    //resizes height
    public void SetHeight(int Height)
    {
        this.Height = Math.max(Height, 1);
    }

    //resizes width and height
    public void Resize(int Width, int Height)
    {
        this.Width = Math.max(Width, 1);
        this.Height = Math.max(Height, 1);
    }
}