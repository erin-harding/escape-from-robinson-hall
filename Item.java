/**
 * Item blueprint for "Escape from Robinson Hall."
 * Stores each item's name, description, location in the room, and whether it can be collected/put in the player's backpack
 * Stores ASCII image to be displayed when inspected.
 *
 * @Erin Harding
 * @2026-12-04
 */
public class Item // Create Item class
{
    // Create private fields for item's name, description, location, art, and collectibility 
    private String name;
    private String description;
    private String location;
    private String asciiArt = ""; 
    private boolean collectible;
    public Item(String name, String description, String location, boolean collectible) // Create constructor to initialize fields
    {
        this.name = name;
        this.description = description;
        this.location = location;
        this.collectible = collectible;
    }
    // Create getters for name, description, and location of item
    public String getName() 
    { 
        return name; 
    }
    public String getDescription() 
    { 
        return description; 
    }
    public String getLocation() 
    { 
        return location; 
    }
    // Check item's collectibility status
    public boolean isCollectible() 
    { 
        return collectible; 
    }
    // Setter method to save the ASCII image assigned to item
    public void setAsciiArt(String asciiArt) 
    {
        this.asciiArt = asciiArt;
    }
    // Getter method to return the ASCII image so GameDriver can print it
    public String getAsciiArt() 
    {
        return asciiArt;
    }
    // Use toString to return formatted summary of the item
    public String toString()
    {
        return " - " + name + ": " + description;
    }
 }