/**
 * Builds Room 2 (Lab Room 325) with Instructor Fahim and all room items.
 *
 * @Erin Harding
 * @2026-12-04
 */
public class Room2 // Create Room2 class
{
    // Build and return Room 2 (Lab Room 325)
    public static RoomDesign create() 
    {
        // Create Instructor Fahim (name, required item, riddle hint, trivia question, answer)
        Instructor fahim = new Instructor(
            "Instructor Fahim",
            "USB Drive",
            "I have keys that open no doors, a space with no room, and an escape you can’t use to leave.\nCheck where I sit to find the item you seek.",
            "\n\"Which line of code correctly checks if two Strings, a and b, have the exact same text?\"\nA) a == b\nB) a.equals(b)\nC) a && b",
            "B"
        );

        // Create Room 2 with its name, description, and instructor
        RoomDesign room2 = new RoomDesign(
            "Lab Room 325",
            "Rows of tables line the lab, Instructor Fahim is waiting by the podium.",
            fahim
        );

        // Scenery item details and collectibility status (false = stays in the room)
        Item boardMessage = new Item(
            "Whiteboard Message",
            "A note in red marker reads:\n'Not all comparisons are equal, never use == to compare Strings!'",
            "Whiteboard",
            false
        );
        boardMessage.setAsciiArt(
            "  ____________\n" +
            " | ~~~~~~~    |\n" +
            " | ~~~~~~==~~ |\n" +
            " |____________|"
        );


        // Key item details and collectibility status(true = can be placed in backpack)
        Item usbDrive = new Item(
            "USB Drive",
            "A silver flash drive, resting right next to the keyboard.",
            "Instructor's Desk",
            true
        );
        usbDrive.setAsciiArt(
            "(o====|]\n"
        );
        
        // Decoy item details and collectibility status(true = can be placed in backpack)
        Item rubberDuck = new Item(
            "Rubber Duck",
            "A bright blue rubber duck, it's silently judging you.",
            "Middle Row of Desks",
            true
        );
        rubberDuck.setAsciiArt(
            " <(o )\n" +
            "  ( > }"
        );

        // Decoy item details and collectibility status(true = can be placed in backpack)
        Item charger = new Item(
            "Laptop Charger",
            "A tangled laptop charger plugged into the floor outlet.",
            "Back Row of Desks",
            true
        );
        charger.setAsciiArt(
            "  ______\n" +
            " [______]~~~~~~I="
        );

        // Add all four items to Room 2
        room2.addItem(boardMessage);
        room2.addItem(usbDrive);
        room2.addItem(rubberDuck);
        room2.addItem(charger);

        // Return to room2 to GameDriver
        return room2;
    }
}