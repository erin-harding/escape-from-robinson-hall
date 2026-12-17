/**
 * Instructor blueprint for "Escape from Robinson Hall".
 * Stores each instructor's name, required key item, riddle hint, trivia question, and correct answer
 * Checks whether the player's answer to instructor's trivia question is correct.
 * 
 * @Erin Harding
 * @2026-12-04
 */
public class Instructor // Create Instructor class
{
    // Create private fields for name, key item, hint riddle, trivia question, and answer
    private String name;
    private String requiredItemName;
    private String hint;
    private String question;
    private String answer;

    // Create constructor to initialize fields
    public Instructor(String name, String requiredItemName, String hint, String question, String answer) 
    {
        this.name = name;
        this.requiredItemName = requiredItemName;
        this.hint = hint;
        this.question = question;
        this.answer = answer;
    }

    // Create getter methods for name, key item, hint riddle, and trivia question
    public String getName() 
    { 
        return name; 
    }
    public String getRequiredItemName() 
    { 
        return requiredItemName; 
    }
    public String getHint() 
    { 
        return hint; 
    }
    public String getQuestion() 
    { 
        return question; 
    }
    // Create method to check if player's answer matches correct answer (ignore case)
    public boolean checkAnswer(String guess) 
    {
        return guess.equalsIgnoreCase(answer);
    }
}