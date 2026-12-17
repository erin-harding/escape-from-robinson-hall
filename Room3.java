/**
 * Builds Room 3 (Classroom 323) with Professor Morris and all room items.
 *
 * @Erin Harding
 * @2026-12-04
 */
public class Room3 // Create Room3 class
{
    // Builds and returns Room 3 (Classroom 323) 
    public static RoomDesign create() 
    {
        // Create Professor Morris (name, required item, riddle hint, trivia question, answer)
        Instructor morris = new Instructor(
            "Professor Morris",
            "Java Textbook",
            "I have a spine, but no bones.\nI live where the key item hides in plain sight.",
            "\n\"What Java keyword exits a switch statement to prevent falling through to the next case?\"",
            "break"
        );

        // Create Room 3 with its name, description, and instructor
        RoomDesign room3 = new RoomDesign(
            "Classroom 323",
            "The final classroom before winter break. Professor Morris stands near his desk.",
            morris
        );

        // Scenery item details and collectibility status (false = stays in the room)
        Item slides = new Item(
            "Lecture Slides",
            "A slide is glowing on the screen showing an example switch statement:\n'Just like this code, you need to end this semester with a break!'",
            "Projector Screen",
            false
        );
        slides.setAsciiArt(
            " ____________\n" +
            "| [ ]~~~~~~~:|\n" +
            "| * ~~~~~~~~ |\n" +
            "| * ~~~~~~~; |\n" +
            "|____________|"
        );
        
        // Decoy item details and collectibility status(true = can be placed in backpack)
        Item goat = new Item(
            "Goat Figurine",
            "A plastic goat figurine wearing stylish eyeglasses.",
            "Professor's Desk",
            true
        );
        goat.setAsciiArt(
            "  `\\__/`\n" +
            " <(o-o)>\n" +
            "   \\o/(______)>\n" +
            "     //|| //||"
        );
        
        // Key item details and collectibility status(true = can be placed in backpack)
        Item textbook = new Item(
            "Java Textbook",
            "A thick Object-Oriented Programming textbook is sticking out from the middle shelf.",
            "Bookshelf",
            true
        );
        textbook.setAsciiArt(
            " __________\n" +
            "|| ========|\n" +
            "|| /(o)>   |\n" +
            "|| /(/ )~~~|\n" +
            "|| ~~~~~~  |\n" +
            "||_________|"
        );

        // Decoy item details and collectibility status(true = can be placed in backpack)
        Item notebook = new Item(
            "Notebook",
            "A beat-up notebook full of frantic Java scribbling and 'WHY WON'T THIS COMPILE?!' in the margins.",
            "Student Desks",
            true
        );
        notebook.setAsciiArt(
            " __________\n" +
            "|c|~~~~~~~~|\n" +
            "|c|~~~~~~~~|\n" +
            "|c|~~~~~~~~|\n" +
            "|c|~~~~~~~~|\n" +
            "|c|________|"
        );

        // Add all four items to Room 3
        room3.addItem(slides);
        room3.addItem(goat);
        room3.addItem(textbook);
        room3.addItem(notebook);
        
        // Return room3 to GameDriver
        return room3;
    }
}