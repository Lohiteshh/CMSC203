package assignment1;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;


public class ESPGame {
	
	private static final String COLOR_BLACK = "Black";
    private static final String COLOR_WHITE = "White";
    private static final String COLOR_RED = "Red";
    private static final String COLOR_GREEN = "Green";
    private static final String COLOR_BLUE = "Blue";
    private static final String COLOR_YELLOW = "Yellow";
    private static final String COLOR_ORANGE = "Orange";
    private static final String COLOR_PINK = "Pink";
    private static final String COLOR_PURPLE = "Purple";
    private static final String COLOR_BROWN = "Brown";
    private static final String COLOR_GRAY = "Gray";
    private static final String COLOR_VIOLET = "Violet";
    private static final String COLOR_MAGENTA = "Magenta";
    private static final String COLOR_CYAN = "Cyan";
    private static final String COLOR_MAROON = "Maroon";
    private static final String COLOR_LIME = "Lime";

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int correctGuesses = 0;
        
        System.out.println("CMSC203 Assignment1: Test your ESP skills!");
        System.out.print("Enter the filename: ");
        String filename = scanner.nextLine();
        
        System.out.println("There are sixteen colors from a file:");
        System.out.println("1 black");
        System.out.println("2 white");
        System.out.println("3 gray");
        System.out.println("4 silver");
        System.out.println("5 maroon");
        System.out.println("6 red");
        System.out.println("7 purple");
        System.out.println("8 fuchsia");
        System.out.println("9 green");
        System.out.println("10 lime");
        System.out.println("11 olive");
        System.out.println("12 yellow");
        System.out.println("13 navy");
        System.out.println("14 blue");
        System.out.println("15 teal");
        System.out.println("16 aqua");

        for (int i = 0; i < 3; i++) {
            int randomNumber = random.nextInt(16) + 1;
            String selectedColor = "";
            
            switch (randomNumber) {
                case 1: selectedColor = COLOR_BLACK; break;
                case 2: selectedColor = COLOR_WHITE; break;
                case 3: selectedColor = COLOR_RED; break;
                case 4: selectedColor = COLOR_GREEN; break;
                case 5: selectedColor = COLOR_BLUE; break;
                case 6: selectedColor = COLOR_YELLOW; break;
                case 7: selectedColor = COLOR_ORANGE; break;
                case 8: selectedColor = COLOR_PINK; break;
                case 9: selectedColor = COLOR_PURPLE; break;
                case 10: selectedColor = COLOR_BROWN; break;
                case 11: selectedColor = COLOR_GRAY; break;
                case 12: selectedColor = COLOR_VIOLET; break;
                case 13: selectedColor = COLOR_MAGENTA; break;
                case 14: selectedColor = COLOR_CYAN; break;
                case 15: selectedColor = COLOR_MAROON; break;
                case 16: selectedColor = COLOR_LIME; break;
            }

            System.out.println("\nRound " + (i + 1));
            System.out.println("\nI am thinking of a color.");
            System.out.println("Is it one of the list of colors above?");
            System.out.print("Enter your guess: ");
            String userGuess = scanner.nextLine().trim().toLowerCase();

            System.out.println("\nI was thinking of " + selectedColor + ".");

            if (userGuess.equalsIgnoreCase(selectedColor)) {
                correctGuesses++;
            }
        }

        System.out.println("\nGame Over");
        System.out.println("You guessed " + correctGuesses + " out of 3 colors correctly.");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Describe yourself: ");
        String description = scanner.nextLine();

        System.out.print("Due Date: ");
        String dueDate = scanner.nextLine();

        System.out.println("\nUser Name: " + name);
        System.out.println("User Description: " + description);
        System.out.println("Date: " + dueDate);
    }
}