/**
 * Builds Room 1 (Lobby) with Student Teacher Bibi and all room items.
 *
 * @Erin Harding
 * @2026-12-04
 */
public class Room1 // Create Room1 class
{
    // Builds and returns Room 1 (Lobby) 
    public static RoomDesign create() 
    {
        // Create Student Teacher Bibi (name, required item, riddle hint, trivia question, answer)
        Instructor bibi = new Instructor(
            "Student Teacher Bibi",
            "ID Card",
            "I take your dollars and drop you a snack.\nCheck my silver tray for the item you lack.",
            "\n\"What single Java keyword do you type to create a new object from a class?\"",
            "new"
        );

        // Create Room 1 with its name, description, and instructor
        RoomDesign room1 = new RoomDesign(
            "Lobby",
            "You are standing in the quiet lobby of Robinson Hall. The front doors are locked tight.",
            bibi
        );

        // Scenery item details and collectibility status (false = stays in the room)
        Item flyer = new Item(
            "flyer",
            "A colorful flyer pinned to the board reads:\n'Textbook Exchange today: Out with the old and in with the NEW!'",
            "Bulletin Board",
            false
        );
        flyer.setAsciiArt(
            " |~~~~~~~~~|\n" +
            " |old [ | ]|\n" +
            " |[ | ] new|\n" +
            " |~~~~~~~~~|\n" +
            " |_________|"
        );

        // Decoy item details and collectibility status(true = can be placed in backpack)
        Item coffee = new Item(
            "Coffee",
            "A half-full cup of lukewarm coffee left behind by a tired CS student.",
            "Tutor Corner",
            true
        );
        coffee.setAsciiArt(
            "  ______\n" +
            " |------|\n" +
            " | JAVA |\n" +
            " \\-====-/\n" +
            "  |____|"
        );

        // Decoy item details and collectibility status (true = can be placed in backpack)
        Item airpods = new Item(
            "Airpods",
            "A white charging case sitting on the couch cushion with one earbud missing.",
            "Study Lounge",
            true
        );
        airpods.setAsciiArt(
            " ____\n" +
            "/__ p\\\n" +
            "|____|"
        );

        // Key item details and collectibility status (true = can be placed in backpack)
        Item studentId = new Item(
            "ID Card",
            "Rowan Student ID card...hey, that looks like you!",
            "Vending Machine",
            true
        );
        studentId.setAsciiArt(
            "  __________\n" +
            " |(-_-)~~~~ |\n" +
            " |==========|\n" +
            " |__________|"
        );

        // Add all four items to Room 1
        room1.addItem(flyer);
        room1.addItem(coffee);
        room1.addItem(airpods);
        room1.addItem(studentId);

        // Return room1 to GameDriver
        return room1;
    }
}