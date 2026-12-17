/**
 * Acts as a blueprint for each room in "Escape from Robinson Hall."
 * Stores the room's name, description, assigned instructor, and list of explorable items.
 * Includes methods to add, find, and remove items as the player searches the room.
 *
 * @Erin Harding
 * @2026-12-04
 */
// Import ArrayList so each room can hold its own list of Item objects
import java.util.ArrayList;
public class RoomDesign // Create class RoomDesign
{
    // Create private fields: roomName (String), description (String), roomItems (ArrayList<Item>), instructor (Instructor)
    private String roomName;
    private String description;
    private ArrayList<Item> roomItems;
    private Instructor instructor;
    // Create constructor RoomDesign(String roomName, String description, Instructor instructor)
    public RoomDesign(String roomName, String description, Instructor instructor)
    {
        // Initialize roomName, description, and instructor
        this.roomName = roomName;
        this.description = description;
        this.instructor = instructor;
        // Initialize roomItems as new empty ArrayList<Item>
        this.roomItems = new ArrayList<Item>();
    }
    public String getRoomName() // Create getter getRoomName() returning String
    {
        return roomName;
    }
    public String getDescription() // Create getter getDescription() returning String
    {
        return description;
    }
    public ArrayList<Item> getRoomItems() // Create getter getRoomItems() returning ArrayList<Item>
    {
        return roomItems;
    }
    public Instructor getInstructor() // Create getter getInstructor() returning Instructor
    {
        return instructor;
    }
    public void addItem(Item item) // Create method addItem(Item item) to add an Item object to roomItems
    {
        if (item != null) // If item exists
        {
            roomItems.add(item); // Add item to room
        }
    }
    public Item findItem(String itemName) // Create method findItem(String itemName) returning Item
    {
        for (Item item : roomItems) // For-each loop to run through roomItems ArrayList
        {
            if (item.getName().equalsIgnoreCase(itemName)) // Search roomItems for a matching name (ignore case)
            {
                return item;
            }
        }
        return null;
    }
    public Item removeItem(String itemName) // Create method to remove item from room 
    {
        Item foundItem = findItem(itemName);  // Search for the item in the room
        if (foundItem != null)  // The item is still in room
        {
            roomItems.remove(foundItem);
        }
        return foundItem;
    }
    public String toString() // Create method toString() returning String with a summary of the room 
    {
        return "Room: " + roomName + " | " + description + " | Items in room: " + roomItems.size();
    }
}