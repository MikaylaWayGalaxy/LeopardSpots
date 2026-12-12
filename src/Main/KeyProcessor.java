/* This will handle the "Hot Key" system. */

package Main;

import logic.Control;
import timer.stopWatchX;

public class KeyProcessor{
	// Static Fields
	private static char last = ' ';			// For debouncing purposes
	private static stopWatchX sw = new stopWatchX(250);
	
	// Static Method(s)
	public static void processKey(char key){
		if(key == ' ')							//Mikayla 11-6-25: modified to handle if keys are released
		{
			Main.Moving = false;				//no key pressed => not moving
			return;
		}
		// Debounce routine below...
		if(key == last)
			if(sw.isTimeUp() == false)			return;
		last = key;
		sw.resetWatch();

		//Mikayla 11-6-25: added support for wasd and space
		switch(key)
		{
		case ('%'):								//ESC key
			System.exit(0);
			break;
		case ('w'):
			Main.Facing = "Up";
			Main.Moving = true;
			Main.Interact = false;
			break;
		case ('a'):
			Main.Facing = "Left";
			Main.Moving = true;
			Main.Interact = false;
			break;
		case ('s'):
			Main.Facing = "Down";
			Main.Moving = true;
			Main.Interact = false;
			break;
		case ('d'):
			Main.Facing = "Right";
			Main.Moving = true;
			Main.Interact = false;
			break;
		case ('$'):								//spacebar
			Main.Interact = !Main.Interact;
			break;
		case ('m'):
			// For mouse coordinates
			Control.isMouseCoordsDisplayed = !Control.isMouseCoordsDisplayed;
			break;
		default:								//if any other key is pressed, stop moving
			Main.Moving = false;
		}
	}
}