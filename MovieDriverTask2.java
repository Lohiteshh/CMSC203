package lab1;
import java.util.Scanner;

public class MovieDriver {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
	        String continueResponse;

	        do {
	            // Create a new movie object
	            Movie movie = new Movie();

	            // Prompt the user to enter the title of a movie
	            System.out.print("Enter the title of the movie: ");
	            // Read in the line that the user types
	            String title = scanner.nextLine();
	            // Set the title in the movie object
	            movie.setTitle(title);

	            // Prompt the user to enter the movie’s rating
	            System.out.print("Enter the rating of the movie: ");
	            // Read in the line that the user types
	            String rating = scanner.nextLine();
	            // Set the rating in the movie object
	            movie.setRating(rating);

	            // Prompt the user to enter the number of tickets sold at an unnamed theater
	            System.out.print("Enter the number of tickets sold: ");
	            // Read in the integer that the user types
	            int soldTickets = scanner.nextInt();
	            // Set the number of tickets sold in the movie object
	            movie.setSoldTickets(soldTickets);

	            // Clear the scanner buffer
	            scanner.nextLine();

	            // Print out the information using the movie’s toString method
	            System.out.println(movie);

	            // Ask the user if they want to continue
	            System.out.print("Do you want to enter another movie? (yes/no): ");
	            continueResponse = scanner.nextLine();

	        } while (continueResponse.equalsIgnoreCase("yes"));

	        // Close the scanner
	        scanner.close();
	    }
	}
