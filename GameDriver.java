/**
 * The main driver class that runs "Escape from Robinson Hall."
 * It controls the game's start screen, main loop, player menus and submenus, time penalties, hallway transitions, and win/lose/quit messages.
 *
 * @Erin Harding
 * @2026-12-04
 */
// Import Scanner to read player input and ArrayList
import java.util.ArrayList;
import java.util.Scanner;
public class GameDriver // Create class GameDriver
{
    public static void main(String[] args) // Create main method
    {
        Scanner input = new Scanner(System.in); // Create Scanner object
        // Create int variables for time penalties
        int inspectTime = 15;  // inspecting an item
        int collectTime = 10; // collecting an item
        int hintTime = 10; // asking for a hint
        int questionTime = 15; // presenting key item to get trivia question
        int roomChangeTime = 60; // completing a room
        int wrongAnswerPenalty = 60; // wrong answer to trivia question
        int missingItemPenalty = 30; // attempting to present key item/unlock room without key item
        // Print welcome banner and instructions / call printWelcome()
        printWelcome();
        // Prompt player for if they want to start or exit
        System.out.print("Ready to start? (Y/N): ");
        String startChoice = getInput(input);

        // While validation loop to prevent invalid input and allow player to try again
        while (!startChoice.equalsIgnoreCase("Y") && !startChoice.equalsIgnoreCase("N"))
        {
            System.out.print("***ERROR** Please enter Y (start) or N (quit): ");
            startChoice = getInput(input);
        }
        if (startChoice.equalsIgnoreCase("N")) // Players chooses not to continue
        {
            System.out.println("Regroup and come back when you’re ready to escape!");
            input.close();
            return;
        }
        // Prompt player for name 
        System.out.print("ENTER YOUR NAME: ");
        String playerName = getInput(input);
        System.out.printf("Okay %s, let’s get going!%n", playerName);

        // Build Room1 (Lobby), Room2 (Lab room 325), Room3 (Classroom 323) using Room#.create()
        RoomDesign room1 = Room1.create();
        RoomDesign room2 = Room2.create();
        RoomDesign room3 = Room3.create();
        // Create Player object starting in Room 1
        Player player = new Player(playerName, room1);
        // Create boolean variables hasEscaped = false and keepPlaying = true
        boolean hasEscaped = false;
        boolean keepPlaying = true;
        // Main game while loop that continues as long as there is time remaining and the player doesn't choose quit the game
        while (player.getTimeRemaining() > 0 && !hasEscaped && keepPlaying) 
        {
            RoomDesign currentRoom = player.getCurrentRoom();
            // Print current room banner and time left
            System.out.printf("%n================================%nLOCATION: %s%nTIME REMAINING: %s%n================================%n",
                currentRoom.getRoomName(), player.getFormattedTime());
            // Display menu options 1-4
            System.out.printf("1. Look around%n2. Talk to instructor (%s)%n3. Check backpack%n4. Quit game%n",
                currentRoom.getInstructor().getName());
            // Prompt player to input menu option 
            System.out.print("\nEnter your choice (1-4): ");
            String choice = getInput(input);
            switch (choice) // Switch statement to control execution of the player's choice
            {
                case "1": // Look around: opens submenu 
                    System.out.printf("%n%s%n", currentRoom.getDescription());
                    boolean lookingAround = true; 
                    while (lookingAround && player.getTimeRemaining() > 0) // While loop that keeps running while player is exploring and still has time remaining
                    {
                        ArrayList<Item> roomItems = currentRoom.getRoomItems();  // Get list of areas/items to explore in current room 
                        System.out.printf("%n— Look Around (Time Left: %s) —%n", player.getFormattedTime()); // Constantly displays remaining time
                        if (roomItems.isEmpty()) // Check if all items have been removed from the room
                        {
                            System.out.println("There are no areas left to explore in this room.");
                            lookingAround = false; // Exit back to main menu
                        }
                        else // There is still at least one item left in the room
                        {
                            System.out.println("Areas you can explore");
                            for (int i = 0; i < roomItems.size(); i++)  // For loop to go through each item in roomItems using index i
                            {
                                System.out.printf("%d. %s%n", i + 1, roomItems.get(i).getLocation()); // Display 1,2,3.. and area name
                            }
                            System.out.println("0. Return to main menu"); // Exit option
                            System.out.print("\nChoose an area to explore (or 0 to go back): "); // Prompt player for choice
                            while (!input.hasNextInt()) // Validation check: keep looping error message as long as the player did not type a number
                            {
                                getInput(input); // Throws away the invalid text and clears the screen
                                // Re-print Look around menu 
                                System.out.printf("Invalid input. Please enter a number.%n%n— Look Around (Time Left: %s) —%nAreas you can explore%n",
                                    player.getFormattedTime());
                                for (int i = 0; i < roomItems.size(); i++)  // For loop to go through each item in roomItems using index i
                                {
                                    System.out.printf("%d. %s%n", i + 1, roomItems.get(i).getLocation()); // Display areas
                                }
                                System.out.println("0. Return to main menu"); // Exit option
                                System.out.print("Choose an area to explore (or 0 to go back): "); // Prompt player for choice
                            }
                            int areaChoice = input.nextInt();
                            getInput(input); // Prevent error: runs input.nextLine() to clear buffer and clears the screen
                            if (areaChoice == 0) // Player chooses to return to main menu
                            {
                                lookingAround = false; // Exit the Look Around loop
                            }
                            else if (areaChoice < 1 || areaChoice > roomItems.size()) // Check for invalid choice
                            {
                                System.out.println("That area number doesn’t exist. Try again.");
                            }
                            else // Player chooses valid option 
                            {
                                Item selectedItem = roomItems.get(areaChoice - 1); // Get matching area/item taking arrays starting at 0 into account
                                System.out.printf("%nYou walk over to the %s. %n%n", selectedItem.getLocation()); // Display area name
                                System.out.printf("You see: %s%n%n", selectedItem.getName()); // Display item name
                                // Offer to inspect the item or go back to the look around list
                                System.out.printf("1. Inspect %s (-%d seconds)%n", selectedItem.getName(), inspectTime); // Display option 1 with time cost
                                System.out.println("2. Return to Look Around menu\n");  // Display option 2
                                System.out.print("Enter your choice  (1-2): "); // Prompt player for choice
                                String areaAction = getInput(input);
                                while (!areaAction.equals("1") && !areaAction.equals("2")) // While loop to prevent invalid choice and keep asking until player inputs 1 or 2
                                {
                                    System.out.print("***ERROR** Please enter 1 to inspect the item or 2 to return to the menu: ");
                                    areaAction = getInput(input);
                                }
                                if (areaAction.equals("1")) // Player chooses to inspect item
                                {
                                    player.deductTime(inspectTime); // Apply time penalty for inspecting item
                                    System.out.printf("%nYou inspect the %s (-%d seconds).%n%n", selectedItem.getName(), inspectTime); // Confirms inspection of item and time deduction
                                    System.out.println(selectedItem.getDescription()); // Displays item description
                                    System.out.println();
                                    if (!selectedItem.getAsciiArt().isEmpty()) //Display ASCII image of item if it exists
                                    {
                                        System.out.println(selectedItem.getAsciiArt());
                                    }
                                    if (player.getTimeRemaining() > 0) // Only offer option to pick up item if player has time remaining
                                    {
                                        if (selectedItem.isCollectible()) // Offer to pick up item only if it is collectible 
                                        {
                                            System.out.printf("%nPick up %s? (Y/N): ", selectedItem.getName()); // Ask player if they want to pick up item
                                            String takeChoice = getInput(input);
                                            // While validation loop to prevent invalid input and allow player to keep trying
                                            while (!takeChoice.equalsIgnoreCase("Y") && !takeChoice.equalsIgnoreCase("N"))
                                            {
                                                System.out.print("***ERROR** Please enter Y (pick up item) or N (leave it there): ");
                                                takeChoice = getInput(input);
                                            }
                                            if (takeChoice.equalsIgnoreCase("Y")) // Player chooses to pick up item
                                            {
                                                Item taken = currentRoom.removeItem(selectedItem.getName()); // Remove item from room
                                                player.pickUpItem(taken); // Adds removed item into player backpack
                                                player.deductTime(collectTime); // Apply time penalty for collecting item
                                                System.out.printf("Added %s to your backpack (-%d seconds).%n", taken.getName(), collectTime); // Confirm item is picked up and time is deducted
                                            }
                                        }
                                        else // Item is not collectible
                                        {
                                            System.out.println("(This is part of the room and can't be placed in your backpack)");
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;

                case "2": // Talk to instructor
                    Instructor instructor = currentRoom.getInstructor(); // Get instructor assigned to current room
                    boolean talking = true;  
                    while (talking && player.getTimeRemaining() > 0) // Conversation while loop repeats while talking and player still has time left
                    {
                        // Sub-menu options 1-3
                        System.out.printf("%n— Talking to %s (Time Left: %s) —%n1. Ask for a hint%n2. Present key item%n0. Return to main menu%n",
                            instructor.getName(), player.getFormattedTime()); 
                        System.out.print("Enter your choice (0-2): "); // Prompt player for choice 
                        String talkChoice = getInput(input); 
                        if (talkChoice.equals("1")) // Player asks for hint
                        {
                            if (player.hasItem(instructor.getRequiredItemName())) // Check if player has key item already
                            {
                                System.out.printf("%n%s says: You don’t need a hint, you already have the item you need!%n", instructor.getName()); 
                            }
                            else // Player does not have key item
                            {
                                player.deductTime(hintTime); // Apply time penalty for asking for a hint
                                System.out.printf("%n%s says: \"%s\" (-%d seconds)%n", instructor.getName(), instructor.getHint(), hintTime);
                            } 
                        }
                        else if (talkChoice.equals("2")) // Player presents key item to instructor
                        {
                            if (!player.hasItem(instructor.getRequiredItemName())) // Player does not have required key item
                            {
                                player.deductTime(missingItemPenalty); // Apply time penalty for not having key item
                                System.out.printf("%n%s says \"Hmm, looks like you don’t have the right item yet.\nGo take another look around!\" (-%d seconds)%n", 
                                instructor.getName(), missingItemPenalty); // Error message to player and time deduction
                            }
                            else // Player does have key item
                            {
                                player.deductTime(questionTime); // Apply time penalty for receiving trivia question
                                System.out.printf("%n%s says: \"Great job, you found the %s! (-%d seconds)%n%nBefore you go, answer this question and show me what you’ve learned:%n", instructor.getName(), 
                                    instructor.getRequiredItemName(), questionTime);
                                System.out.println(instructor.getQuestion()); // Get question assigned to instructor
                                System.out.println(); // New line to improve readability 
                                System.out.print("Enter your answer: "); // Prompt player to answer question
                                String guess = getInput(input);
                                if (instructor.checkAnswer(guess)) // Player answers correctly
                                {
                                    if (currentRoom != room3)
                                    {
                                        player.deductTime(roomChangeTime); // Apply time penalty for completing/moving rooms
                                    }
                                    // Check current room to decide where to go next
                                    if (currentRoom == room1) // Player is currently in room 1
                                    {
                                        System.out.printf("%n%s says \"Correct! Make your way to Lab room 325%n...Instructor Fahim has the lab code for your final assignment.\"%n", 
                                            instructor.getName());
                                        System.out.printf("%nYou walk out to the hallway…(-%d seconds)%n", roomChangeTime);
                                        if (player.getTimeRemaining() > 0) // Player has time remaining
                                        {
                                            keepPlaying = runElevatorPuzzle(player, input, wrongAnswerPenalty); // Run Elevator vs. Stairs transition
                                            if (keepPlaying) // Player does not quit game during elevator puzzle block
                                            {
                                                player.setCurrentRoom(room2); // Move the player into Room 2 (lab)
                                            } 
                                        }
                                    }
                                    else if (currentRoom == room2) // Player is currently in room 2
                                    {
                                        System.out.printf("%n%s says \"Correct! Make your way to Classroom 323%n...Professor Morris is waiting for you.\"%n", instructor.getName());
                                        System.out.printf("%nYou walk down the hall to Classroom 323. (-%d seconds)%n", roomChangeTime); 
                                        player.setCurrentRoom(room3); // Move the player into Room 3 (classroom)
                                    }
                                    else if (currentRoom == room3) // Player is currently in room 3
                                    {
                                        System.out.printf("%n%s says \"Correct! You’ve earned the title of honorary GOAT.\"%n%n", instructor.getName());
                                        hasEscaped = true; // End main loop
                                    }
                                    talking = false; // End conversation loop
                                }
                                else // Player answers incorrectly
                                {
                                    player.deductTime(wrongAnswerPenalty); // Apply time penalty for wrong answer
                                    System.out.printf("%nNot quite! Try again or go back to check for clues (-%d seconds).%n", wrongAnswerPenalty); 
                                }
                            }
                        }
                        else if (talkChoice.equals("0")) // Player chooses to return to main menu
                        {
                            talking = false; // End conversation loop
                        }
                        else // Invalid choice
                        {
                            System.out.println("***ERROR***. Please choose 0, 1, or 2"); // Error message
                        }
                    }
                    break; 

                case "3": // Check backpack
                    ArrayList<Item> backpack = player.getBackpack(); // Get backpack
                    System.out.printf("%n*ZIP* You open your backpack:%n");
                    if (backpack.isEmpty()) // Backpack is empty, display error message
                    {
                        System.out.println("Nothing is in here. Look around the room for items you may need.");
                    }
                    else // Backpack has at least one item, run through items in backpack
                    {
                        for (Item item : backpack) // For-each loop to run through all backpack items
                        {
                            System.out.println(item); // Calls Item's toString() method to display summary of Item
                        }
                    }
                    break;

                case "4": // Exit game
                    keepPlaying = false; // End main loop
                    break; 

                default: // Invalid input: error/retry message
                    System.out.println("***ERROR** Please enter a number from 1 to 4."); 
                    break;  
            }
        }
        // After main loop ends, check if end game conditions have been met
        if (hasEscaped && player.getTimeRemaining() > 0) // Player escaped with time remaining
        {
            // Display victory message  
            System.out.println(
                "   `))         ((`\n" +
                "     ((_______))\n" +
                " ^/ ~~~       ~~~ \\^\n" +
                "  \\(|||||)^(|||||)/\n" +
                "   \\    \\   /    /\n" +
                "     \\  (o o)  /\n" +
                "      \\=======/\n" +
                "        ~~~~~\n" +
                "         ~~~\n" +
                "          ~"
            );
            System.out.printf("***CONGRATULATIONS, %s!***%n%nhasEscaped = true;%n%nYou outsmarted every instructor and made it out of Robinson Hall with %s left.%n%n"
            , player.getName(), player.getFormattedTime());
            System.out.printf("Close BlueJ and go enjoy your winter break!%n");
        }
        else if (player.getTimeRemaining() <= 0) // Player ran out of time
        {
            System.out.print("\u000C"); // Clear console screen before displaying game over message
            // Display lose message
            System.out.println(
                "***GAME OVER***\n" +
                "    _______\n" +
                "   | 00:00 |\n" +
                "  ***********\n" +
                "Time’s up! Your code didn’t compile in time and neither did your escape.\n" +
                "Your winter break has officially been set to null."
            );
        }
        else // Player chooses to quit game
        {
            // Display quit game message
            System.out.println(
                "Giving up? The door is still locked.\n" +
                "   .---.\n" +
                "  |     |\n" +
                " .-------.\n" +
                " |  (o)  |\n" +
                " |   |   |\n" +
                " '-------'\n" +
                "Hopefully the vending machine has enough snacks to last you until Spring Semester starts\n" +
                "…at least the WiFi is free!"
            );
        }
        input.close(); // Close Scanner 
    }

    public static void printWelcome() // Helper method printWelcome() to display title, story, instructions
    {
        System.out.println(
            "===================================================================================================\n" +
            "                                     ESCAPE FROM ROBINSON HALL                                     \n" +
            "===================================================================================================\n" +
            "It is the last day of the Fall Semester and winter break is finally here…\n" +
            "except the doors of Robinson Hall have been locked and the instructors leave in exactly 10 minutes!\n\n" +
            "To escape, you must make it through the lobby, lab room 325, and classroom 323.\n" +
            "Your OOP instructors won’t let you leave without the right items and the right answers.\n\n" +
            "**************************************************************************************************\n" +
            "                                          HOW TO PLAY                                             \n" +
            "**************************************************************************************************\n" +
            "* Search each room to find clues and collect key items\n" +
            "* Bring the right item to the instructor and solve their trivia question to advance\n" +
            "* You can receive a clue to the location of the key item by asking the instructor for a hint\n" +
            "!WATCH THE CLOCK! Every action costs time and every wrong move carries a time penalty!\n\n" +
            "Good luck! Don’t run out of time or you’ll get trapped in an infinite loop until spring!\n" +
            "**************************************************************************************************\n"
        );
    }
    // Create helper method runElevatorPuzzle (Player player, Scanner input) for choice between elevator puzzle or stairs (-90 seconds) to run between Room1 and Room2
    public static boolean runElevatorPuzzle(Player player, Scanner input, int wrongAnswerPenalty)
    {
        // Set time penalties for actions
        int elevatorTime = 15;
        int stairsTime = 90; 

        System.out.printf("%n===== Hallway Transition: Getting to Lab Room 325 =====%n1. Take the Elevator (solve a quick code puzzle: -%d seconds)%n2. Take the Stairs (no puzzle, but slower: -%d seconds)%n3. Quit game%n",
            elevatorTime, stairsTime);
        System.out.print("Make your choice (1, 2, or 3): "); // Prompt player for choice
        String choice = getInput(input); 
        while (!choice.equals("1") && !choice.equals("2") && !choice.equals("3")) // While loop to prevent invalid input, keeps asking player to enter valid option
        {
            System.out.printf("***ERROR** Please answer 1, 2, or 3: ");
            choice = getInput(input);
        }
        if (choice.equals("1")) // Player chooses to take elevator 
        {
            System.out.println("\nA sticky note on the elevator keypad says:\nThe button you must press is the result of (10 % 3) + 2");
            System.out.println(); // New line to improve readability 
            System.out.print("What is the result?: "); // Prompt player for answer  
            String answer = getInput(input);

            if (answer.equals("3")) // Player answers correctly
            {
                player.deductTime(elevatorTime); // Apply elevator use time penalty
                System.out.printf("Ding! The elevator zooms up to the 3rd floor. (-%d seconds)%n", elevatorTime); 
            }
            else // Player answers incorrectly
            {
                player.deductTime(wrongAnswerPenalty); // Apply wrong answer penalty
                System.out.printf("Wrong button! (-%d seconds)%n%n", wrongAnswerPenalty);
                player.deductTime(stairsTime); // Player forced to take stairs, apply stairs penalty
                System.out.printf("Scanner is now closed.%n%nThe elevator keypad is no longer accepting input%n...looks like you’re taking the stairs after all. (-%d seconds)%n", stairsTime); 
            }
            return true; // Sends true back to main() so game keeps going 
        }
        else if (choice.equals("3")) // Player chooses to quit game
        {
            return false; // Sends false back to main() so keepPlaying becomes false and ends game
        }
        else // Player chooses to take stairs 
        {
            player.deductTime(stairsTime); // Apply stairs time penalty
            System.out.printf("Inside the stairwell is a map that shows Room 325 is on the 3rd floor.%nYou jog up three flights and head into Lab room 325. (-%d seconds)%n", stairsTime); 
            return true; // Sends true back to main() so game keeps going 
        }
    }

    public static String getInput(Scanner input) // Method that reads player’s input and then clears the console screen
    {
        String userInput = input.nextLine(); // Save player’s response as String
        System.out.print("\u000C");  // Form feed character used to clear the screen from BlueJ library
        return userInput; // Send the saved input back to the caller
    }
}