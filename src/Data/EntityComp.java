package Data;

import java.util.Comparator;

//***************************************************************************************************//
// Comparator for entities. Allows sorting entities by their vertical position.                      //
// Last edited 12-6-25                                                                          	 //
//***************************************************************************************************//
public class EntityComp implements Comparator<Entity>
{
    //compare 2 entities by the y position at the bottom of its collision box
    //returns a positive number if E1 > E2, a negative number if E2 > E1, zero if E1 == E2
    public int compare(Entity E1, Entity E2)
    {
        return (E1.GetBorderBottom() - E2.GetBorderBottom());
    }
}
