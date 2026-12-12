package Data;

import java.util.HashMap;

//***************************************************************************************************//
// Game entity. Contains position, sprite, collision, and interaction properties.                    //
// Last edited 12-16-25                                                                              //
//***************************************************************************************************//
public class Entity
{
    //***********************************************************************************************//
    //                                           private fields                                      //
    //***********************************************************************************************//
    private spriteInfo SpriteData;                      //contains position and tag of sprite
    private CollisionBox Border;                        //contains position and dimensions of collision box
    private String Message;                             //message to display if interacted with
    public HashMap<String, Box> InteractZones;          //areas around entity that player must be inside to interact with



    //***********************************************************************************************//
    //                                            constructors                                       //
    //***********************************************************************************************//
    //constructor for entity with message
    //takes in Sprite Data, CollisionBox Data, and Message
    public Entity(spriteInfo Data, CollisionBox Border, String Message)
    {
        SpriteData = new spriteInfo(Data);
        this.Border = new CollisionBox(Border);
        this.Message = Message;
        InteractZones = new HashMap<>();
    }

    //constructor for entity with no message
    //takes in Sprite Data and CollisionBox Data
    public Entity(spriteInfo Data, CollisionBox Border)
    {
        SpriteData = new spriteInfo(Data);
        this.Border = new CollisionBox(Border);
        Message = "NO MESSAGE";
        InteractZones = new HashMap<>();
    }



    //***********************************************************************************************//
    //                                           public methods                                      //
    //***********************************************************************************************//
    //returns the top left position of the sprite
    public Vector2D GetSpriteCoords()
    {
        return SpriteData.getCoords();
    }

    //returns the x coord of the top left of sprite
    public int GetSpriteX()
    {
        return SpriteData.getCoords().getX();
    }

    //returns the y coord of the top left of sprite
    public int GetSpriteY()
    {
        return SpriteData.getCoords().getY();
    }

    //returns the sprite tag
    public String GetTag()
    {
        return SpriteData.getTag();
    }

    //returns the top left position of collision box
    public Vector2D GetBorderTopLeft()
    {
        return Border.GetTopLeft();
    }

    //returns the top right position of collision box
    public Vector2D GetBorderTopRight()
    {
        return Border.GetTopRight();
    }

    //returns the bottom left position of collision box
    public Vector2D GetBorderBottomLeft()
    {
        return Border.GetBottomLeft();
    }

    //returns the bottom right position of collision box
    public Vector2D GetBorderBottomRight()
    {
        return Border.GetBottomRight();
    }

    //returns y at the top of the collision box
    public int GetBorderTop()
    {
        return Border.GetTop();
    }

    //returns y at the bottom of the collision box
    public int GetBorderBottom()
    {
        return Border.GetBottom();
    }

    //returns x at the left of the collision box
    public int GetBorderLeft()
    {
        return Border.GetLeft();
    }

    //returns x at the right of the collision box
    public int GetBorderRight()
    {
        return Border.GetRight();
    }

    //returns a copy of the collision box
    public CollisionBox GetBorder()
    {
        return new CollisionBox(Border);
    }

    //returns message to display when interacting
    public String GetMessage()
    {
        return Message;
    }

    //sets the position of the sprite and collision box, preserving relative position
    public void SetPosition(Vector2D NewPos)
    {
        int XOFFSET = Border.GetTopLeft().getX() - SpriteData.getCoords().getX();
        int YOFFSET = Border.GetTopLeft().getY() - SpriteData.getCoords().getY();
        SpriteData.setCoords(NewPos);
        Border.SetTopLeft(NewPos.getX() + XOFFSET, NewPos.getY() + YOFFSET);
    }
    //test this

    //sets the position of the sprite and collision box, preserving relative position
    public void SetPosition(int X, int Y)
    {
        int XOFFSET = Border.GetTopLeft().getX() - SpriteData.getCoords().getX();
        int YOFFSET = Border.GetTopLeft().getY() - SpriteData.getCoords().getY();
        SpriteData.setCoords(X, Y);
        Border.SetTopLeft(X + XOFFSET, Y + YOFFSET);
    }
    //test this

    //adjust the position of both sprite and collision box
    public void AdjustPosition(int X, int Y)
    {
        SpriteData.adjustCoords(X, Y);
        Border.AdjustTopLeft(X, Y);
    }

    //adjust the position of both sprite and collision box horizontally by X
    public void AdjustX(int X)
    {
        SpriteData.adjustX(X);
        Border.AdjustX(X);
    }

    //adjust the position of both sprite and collision box vertically by Y
    public void AdjustY(int Y)
    {
        SpriteData.adjustY(Y);
        Border.AdjustY(Y);
    }

    //set the top left position of the sprite
    public void SetSpriteCoords(Vector2D Coords)
    {
        SpriteData.setCoords(Coords);
    }

    //set the x coord of the top left of sprite
    public void SetSpriteX(int X)
    {
        SpriteData.setCoords(X, SpriteData.getCoords().getY());
    }

    //set the y coord of the top left of sprite
    public void SetSpriteY(int Y)
    {
        SpriteData.setCoords(SpriteData.getCoords().getX(), Y);
    }

    //sets the sprite tag
    //CAUTION: ensure new tag exists before using
    public void SetTag(String Tag)
    {
        SpriteData.setTag(Tag);
    }

    //set the top left position of the collision box
    public void SetBorderTopLeft(Vector2D Coords)
    {
        Border.SetTopLeft(Coords);
    }

    //reset the collision box using a new box
    public void SetBorder(CollisionBox NewBorder)
    {
        Border = new CollisionBox(NewBorder);
    }

    //set the message to display when interacting with this entity
    public void SetMessage(String Message)
    {
        this.Message = Message;
    }

    //set zones around entity where player can interact
    //takes in a string (containing any combination of WASD) that determines directions that allow interaction, how far interaction is allowed, and the sprite size of this entity
    public void SetInteractZones(String Direction, int Distance)
    {
        InteractZones.clear();                                                  //reset hashmap to prevent multiple calls using the same keys
        Direction = Direction.toUpperCase();                                    //convert string to uppercase to ignore case sensitivity
        for (int i = 0; i < Direction.length(); i++)
        {
            switch(Direction.charAt(i))
            {
            case ('W'):             //zone below entity
                InteractZones.put("W", new Box(Border.GetBottomLeft(), Border.GetWidth(), Distance));
                break;
            case ('S'):             //zone above entity
                InteractZones.put("S", new Box(new Vector2D(Border.GetLeft(), Border.GetTop() - Distance), Border.GetWidth(), Distance));
                break;
            case ('A'):             //zone to the right of entity
                InteractZones.put("A", new Box(Border.GetTopRight(), Distance, Border.GetHeight()));
                break;
            case('D'):              //zone to the left of entity
                InteractZones.put("D", new Box(new Vector2D(Border.GetLeft() - Distance, Border.GetTop()), Distance, Border.GetHeight()));
                break;
            }
        }
    }

    //returns true if the player is facing the proper direction and is inside a zone next to the entity
    public boolean CanInteract(String Facing, CollisionBox PlayerBox)
    {
        if (Facing.equals("Up") && InteractZones.containsKey("W"))
            return (CollisionBox.Collision(PlayerBox, InteractZones.get("W")));
        else if (Facing.equals("Down") && InteractZones.containsKey("S"))
            return (CollisionBox.Collision(PlayerBox, InteractZones.get("S")));
        else if (Facing.equals("Left") && InteractZones.containsKey("A"))
            return (CollisionBox.Collision(PlayerBox, InteractZones.get("A")));
        else if (Facing.equals("Right") && InteractZones.containsKey("D"))
            return (CollisionBox.Collision(PlayerBox, InteractZones.get("D")));
        return false;
    }

    //check for collision with another entity
    public boolean Collision(Entity Other)
    {
        return Border.Collision(Other.GetBorder());
    }

    //check if a point is inside the collision box
    public boolean IsInside(Vector2D Point)
    {
        return Border.IsInside(Point);
    }
}