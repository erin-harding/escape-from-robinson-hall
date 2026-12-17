/**
 * Blueprint for player in "Escape from Robinson Hall."
 * Tracks the player's name, current room, backpack of collected items, and remaining countdown time.
 * Includes methods to manage items, deduct time penalties, and format the clock.
 * 
 * @Erin Harding
 * @2026-12-04
 */
// Import ArrayList so the player can store collected Item objects in a backpack
import java.util.ArrayList;
// Create class Player
public class Player
{
    // Create private fields 
    private String name;
    private ArrayList<Item> backpack;
    private int timeRemaining;
    private RoomDesign currentRoom;
    // Create constructor for new player creation
    public Player(String name, RoomDesign startingRoom)
    {
        // Initialize name and current room
        this.name = name;
        this.currentRoom = startingRoom; 

        // Initialize backpack as a new empty ArrayList<Item>
        this.backpack = new ArrayList<Item>();
        // Set timeRemaining to 600 (10 minutes in seconds)
        this.timeRemaining = 600;
    }
    // Create getter getName() returning String
    public String getName()
    {
        return name; 
    }
    // Create getter getBackpack() returning ArrayList<Item>
    public ArrayList<Item> getBackpack()
    {
        return backpack;
    }
    // Create getter getTimeRemaining() returning int
    public int getTimeRemaining()
    {
        return timeRemaining; 
    }
    // Create getter getCurrentRoom() returning RoomDesign
    public RoomDesign getCurrentRoom()
    {
        return currentRoom; 
    }
    // Create setter setCurrentRoom(RoomDesign currentRoom)
    public void setCurrentRoom(RoomDesign currentRoom)
    {
        this.currentRoom = currentRoom; 
    }
    // Create method pickUpItem(Item item) to add an Item object to backpack
    public void pickUpItem(Item item)
    {
        if (item!= null)
        {
            backpack.add(item);
        }
    }
    // Create method hasItem(String itemName) returning boolean
    public boolean hasItem(String itemName)
    {
        for (Item item : backpack)  // For-each loop to run through all backpack items
        {
            if (item.getName().equalsIgnoreCase(itemName)) // Item is found (ignore case)
            {
                return true;
            }
        }
        return false;
    }
    // Create method to deduct time from player's timer
    public void deductTime(int seconds)
    {
        if (seconds > 0)
        {
            timeRemaining = timeRemaining - seconds; // Subtract seconds from timeRemaining
            if (timeRemaining < 0) // Ensure that timeRemaining never drops below 0
            {
                timeRemaining = 0; // Time less than 0 is set to 0
            }
        }
    }
    public String getFormattedTime() // Create method getFormattedTime() returning String
    {
        int minutes = timeRemaining / 60; // Use integer division (/) for minutes
        int seconds = timeRemaining % 60; // Use modulo (%) for seconds
        if (seconds < 10) // Format seconds with 0 in front if seconds are less than 10 (ex: 1:05 instead of 1:5)
        {
            return minutes + ":0" + seconds;
        }
        else // Seconds is 10 seconds or greater
        {
            return minutes + ":" + seconds;
        }
    }
    public String toString() // Return summary of Player stats using toString()
    {
        return "Player: " + name + " | Time Left: " + getFormattedTime() + " | Items in Backpack: " + backpack.size();
    }
}