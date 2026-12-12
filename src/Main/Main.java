package Main;

import Data.Vector2D;
import Data.spriteInfo;
import Data.CollisionBox;
import Data.Entity;
import Data.EntityComp;
import logic.Control;
import timer.stopWatchX;
import FileIO.EZFileRead;
import java.util.ArrayList;
import java.util.StringTokenizer;
import java.awt.Color;

//***************************************************************************************************//
// Mikayla Fulmer                             			                                        	 //
// CSC 130 Fall 25																					 //
// Final project																					 //
// You control Freyja, an astronaut who has just landed on Mars. Explore the crater and investigate	 //
// the nearby points of interest.																	 //
// Use WASD to move, space to interact, and ESC to exit.											 //
// Last edited 12-16-25                                                                          	 //
//***************************************************************************************************//
public class Main
{
	//***********************************************************************************************//
	//                                      constant static fields                                   //
	//***********************************************************************************************//
	public static final int ScreenWidth = 1280;										//resolution is currently hardcoded as 1280x720p
	public static final int ScreenHeight = 720;										//if you want to use a different resolution, change these 2 constants
	public static final int SpriteSize = 128;										//all sprites in this game are 128x128 pixels
	public static final int StepLength = SpriteSize / 10;							//number of pixels to move per step
	public static final int InteractDistance = SpriteSize / 4;						//maximum distance in pixels before interacting with objects is allowed
	public static final int WalkDelayMS = 150;										//time between steps in milliseconds



	//***********************************************************************************************//
	//                                      mutable static fields                                    //
	//***********************************************************************************************//
	public static String Facing;					//holds direction the player is facing, modified by KeyProcessor
	public static boolean Moving;					//flag for if the player is moving, modified by KeyProcessor
	public static boolean Interact;					//flag for if the player attempts to interact with an entity, modified by KeyProcessor
	public static byte WalkPos;						//position in the player's walk animation, ranges from 0-3
	public static stopWatchX WalkTimer;				//timer object that handles when to display next step in walking animation
	public static Entity Player;					//holds player info
	public static ArrayList<Entity> Entities;		//holds all entities except for the player
	public static CollisionBox MapBorder;			//global map border, player cannot leave these bounds



	//***********************************************************************************************//
	//                                  		    main     		                                 //
	//***********************************************************************************************//
	public static void main(String[] args)
	{
		Control ctrl = new Control();				// Do NOT remove!
		ctrl.gameLoop();							// Do NOT remove!
	}



	//***********************************************************************************************//
	//                        initial conditions before starting game loop                           //
	//***********************************************************************************************//
	public static void start()
	{
		//local variables
		EZFileRead Parser;							//parses text files to set up game
		StringTokenizer Tokens;						//splits strings around a delimiter
		Vector2D StartingPosition;					//player starting position
		spriteInfo InitSprite;						//sprite used to initialize player and entities
		CollisionBox InitBox;						//collision box used to initialize player and entities
		int X, Y, W, H;								//position, width, height, used to initialize entities

		//initialize static variables
		Facing = "Down";
		Moving = false;
		Interact = false;
		WalkPos = 0;

		//initialize player
		StartingPosition = new Vector2D(ScreenWidth / 2 - SpriteSize / 2, ScreenHeight / 4);
		InitSprite = new spriteInfo(StartingPosition, "AstroDown0");
		InitBox = new CollisionBox(StartingPosition.getX() + 47, StartingPosition.getX() + 80, StartingPosition.getY() + 42, StartingPosition.getY() + 127);
		Player = new Entity(InitSprite, InitBox);

		//create map border
		MapBorder = new CollisionBox(72, 1200, 35, 660);

		//read entity data and initialize Entities
		Entities = new ArrayList<>();
		if (!EZFileRead.doesFileExist("EntityData.txt"))					//validate that EntityData.txt exists
		{
			System.out.println("ERROR: EntityData.txt missing");
			System.exit(1);
		}
		Parser = new EZFileRead("EntityData.txt");							//open EntityData.txt
		for (int i = 0; i < Parser.getNumLines(); i++)
		{
			Tokens = new StringTokenizer(Parser.getNextLine(), "*");			//get the next line and split around *'s

			//read sprite data
			X = Integer.valueOf(Tokens.nextToken());								//sprite top left X
			Y = Integer.valueOf(Tokens.nextToken());								//sprite top left y
			InitSprite = new spriteInfo(new Vector2D(X, Y), Tokens.nextToken());	//sprite tag

			//read collision data
			X += Integer.valueOf(Tokens.nextToken());								//horizontal offset from left
			Y += Integer.valueOf(Tokens.nextToken());								//vertical offset from top
			W = Integer.valueOf(Tokens.nextToken());								//width
			H = Integer.valueOf(Tokens.nextToken());								//height
			InitBox = new CollisionBox(new Vector2D(X, Y), W, H);

			//create new entity and add to Entities
			Entities.add(new Entity(InitSprite, InitBox, Tokens.nextToken()));		//message

			//if there's another token, set interact zones
			if (Tokens.hasMoreTokens())
				Entities.get(i).SetInteractZones(Tokens.nextToken(), InteractDistance);	//direction for interact zones
		}
		Entities.sort(new EntityComp());											//sort entities by the bottom of their collision box

		//initialize walk timer
		WalkTimer = new stopWatchX(WalkDelayMS);
	}



	//***********************************************************************************************//
	//                				        update inside game loop  		                         //
	//***********************************************************************************************//
	public static void update(Control ctrl)
	{
		//draw background
		ctrl.addSpriteToFrontBuffer(0, 0, "BG");

		//if enough time has elapsed, update player sprite and position
		if (WalkTimer.isTimeUp())
		{
			if (Moving)
			{
				switch (Facing)
				{
				case ("Down"):
					Player.AdjustY(StepLength);						//attempt to move down
					if (!MapBorder.Encloses(Player.GetBorder()))	//if player is no longer enclosed by the map, negate movement
						Player.AdjustY(-StepLength);
					for (int i = 0; i < Entities.size(); i++)		//if player attempts to walk into an entity, negate movement
						if (Player.Collision(Entities.get(i)))
						{
							Player.AdjustY(-StepLength);
							break;
						}
					if (++WalkPos > 3)								//increment WalkPos and check for an overrun
						WalkPos = 0;
					break;
				case ("Up"):
					Player.AdjustY(-StepLength);					//attempt to move up
					if (!MapBorder.Encloses(Player.GetBorder()))	//if player is no longer enclosed by the map, negate movement
						Player.AdjustY(StepLength);
					for (int i = 0; i < Entities.size(); i++)		//if player attempts to walk into an entity, negate movement
						if (Player.Collision(Entities.get(i)))
						{
							Player.AdjustY(StepLength);
							break;
						}
					if (++WalkPos > 3)								//increment WalkPos and check for an overrun
						WalkPos = 0;
					break;
				case ("Left"):
					Player.AdjustX(-StepLength);					//attempt to move left
					if (!MapBorder.Encloses(Player.GetBorder()))	//if player is no longer enclosed by the map, negate movement
						Player.AdjustX(StepLength);
					for (int i = 0; i < Entities.size(); i++)		//if player attempts to walk into an entity, negate movement
						if (Player.Collision(Entities.get(i)))
						{
							Player.AdjustX(StepLength);
							break;
						}
					if (++WalkPos > 3)								//increment WalkPos and check for an overrun
						WalkPos = 0;
					break;
				case ("Right"):
					Player.AdjustX(StepLength);						//attempt to move right
					if (!MapBorder.Encloses(Player.GetBorder()))	//if player is no longer enclosed by the map, negate movement
						Player.AdjustX(-StepLength);
					for (int i = 0; i < Entities.size(); i++)		//if player attempts to walk into an entity, negate movement
						if (Player.Collision(Entities.get(i)))
						{
							Player.AdjustX(-StepLength);
							break;
						}
					if (++WalkPos > 3)								//increment WalkPos and check for an overrun
						WalkPos = 0;
				}
			}
			else
				WalkPos = 0;										//if not moving, change back to idle frame

			Player.SetTag("Astro" + Facing + WalkPos);				//update player tag

			WalkTimer.resetWatch();									//reset walk timer
		}

		//draw entities above player
		int EntityIndex = 0;										//index to access entities in order
		while(EntityIndex < Entities.size() && Entities.get(EntityIndex).GetBorderBottom() <= Player.GetBorderBottom())
		{
			ctrl.addSpriteToFrontBuffer(Entities.get(EntityIndex).GetSpriteX(), Entities.get(EntityIndex).GetSpriteY(), Entities.get(EntityIndex).GetTag());
			EntityIndex++;
		}

		//draw player
		ctrl.addSpriteToFrontBuffer(Player.GetSpriteX(), Player.GetSpriteY(), Player.GetTag());

		//draw entities below player
		while(EntityIndex < Entities.size())
		{
			ctrl.addSpriteToFrontBuffer(Entities.get(EntityIndex).GetSpriteX(), Entities.get(EntityIndex).GetSpriteY(), Entities.get(EntityIndex).GetTag());
			EntityIndex++;
		}

		//display text if player interacts with an entity
		if (Interact)
			for (int i = 0; i < Entities.size(); i++)
				if (Entities.get(i).CanInteract(Facing, Player.GetBorder()))
					DrawText(Entities.get(i).GetMessage(), new Vector2D(ScreenWidth / 2 - 2 * SpriteSize, ScreenHeight - SpriteSize - 32), ctrl);		//displau message inside a dialog box, see below for details
	}



	//***********************************************************************************************//
	//                				        other static functions  		                         //
	//***********************************************************************************************//
	//draws a dialog box at a position and text inside that box
	//makes words wrap around to stay inside dialog box
	//has enough space for 4 lines with 53 characters per line
	static private void DrawText(String Text, Vector2D TopLeft, Control ctrl)
	{
		String[] Words = Text.split(" ");								//splits message into individual words
		String[] Lines = {"", "", "", ""};									//holds each line of text to display
		int WordIndex = 0;													//iterator for words

		//fill lines with text
		for (int i = 0; i < 4; i++)
			while (WordIndex < Words.length && Lines[i].length() + Words[WordIndex].length() <= 53)		//while there are still more words, and current line still has space
				Lines[i] += Words[WordIndex++] + " ";													//add the next word to the current line

		//draw dialog box
		ctrl.addSpriteToFrontBuffer(TopLeft.getX(), TopLeft.getY(), "DialogBox");

		//draw each line of text
		for (int i = 0; i < 4; i++)
			ctrl.drawString(TopLeft.getX() + 12, TopLeft.getY() + i * 24 + 32, Lines[i], Color.WHITE);
	}
}