import java.util.Scanner;

public class BevShopDriverApp {

    public static void main(String[] args) {
        BevShop bevShop = new BevShop();
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            System.out.println("The current order in process can have at most 3 alcoholic beverages.");
            System.out.println("The minimum age to order an alcohol drink is 21");

            // Start a new order
            startNewOrder(bevShop, scanner);

            // Process adding beverages to the current order
            String addMore = "yes";
            while (addMore.equalsIgnoreCase("yes")) {
                System.out.println("Would you like to add a beverage to your order?");
                System.out.println("Enter 'yes' to add or 'no' to finish the current order:");
                addMore = scanner.nextLine();

                if (addMore.equalsIgnoreCase("yes")) {
                    addBeverageToOrder(bevShop, scanner);
                }
            }

            // Show the total price of the current order
            Order currentOrder = bevShop.getCurrentOrder();
            System.out.println("The total price of the current order is: $" + currentOrder.calcOrderTotal());
            System.out.println("The current order of drinks is " + currentOrder.getTotalItems());
            System.out.println("#------------------------------------#");

            // Check if user wants to start a new order
            System.out.println("Would you like to start a new order? Enter 'yes' or 'no':");
            choice = scanner.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        // Display total sale
        System.out.println("The total amount for all orders: $" + bevShop.totalMonthlySale());

        scanner.close();
    }

    private static void startNewOrder(BevShop bevShop, Scanner scanner) {
        System.out.println("Start please a new order:");
        System.out.println("Would you please enter your name:");
        String customerName = scanner.nextLine();
        System.out.println("Would you please enter your age:");
        int customerAge = Integer.parseInt(scanner.nextLine());

        if (customerAge > 20) {
            System.out.println("Your age is above 20 and you are eligible to order alcohol");
        } else {
            System.out.println("Your age is below 21, you are not eligible to order alcohol");
        }

        System.out.println("Enter order time (9-17):");
        int time = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter day (MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY):");
        Day day = Day.valueOf(scanner.nextLine().toUpperCase());

        bevShop.startNewOrder(time, day, customerName, customerAge);
        System.out.println("Your total order for now is 0.0");
    }

    private static void addBeverageToOrder(BevShop bevShop, Scanner scanner) {
        Order currentOrder = bevShop.getCurrentOrder();

        System.out.println("Choose a beverage type:");
        System.out.println("1. Coffee");
        System.out.println("2. Alcohol");
        System.out.println("3. Smoothie");
        String beverageChoice = scanner.nextLine();

        System.out.println("Enter beverage name:");
        String bevName = scanner.nextLine();
        System.out.println("Enter beverage size (SMALL, MEDIUM, LARGE):");
        Size size = Size.valueOf(scanner.nextLine().toUpperCase());

        switch (beverageChoice) {
            case "1":
                System.out.println("Add extra shot? (true/false):");
                boolean extraShot = Boolean.parseBoolean(scanner.nextLine());
                System.out.println("Add extra syrup? (true/false):");
                boolean extraSyrup = Boolean.parseBoolean(scanner.nextLine());
                bevShop.processCoffeeOrder(bevName, size, extraShot, extraSyrup);
                break;
            case "2":
                if (currentOrder.findNumOfBeveType(Type.ALCOHOL) < 3) {
                    bevShop.processAlcoholOrder(bevName, size);
                    System.out.println("Your current alcohol drink order is less than 4");
           
                    }else if (currentOrder.findNumOfBeveType(Type.ALCOHOL) == 3) {
                    	System.out.println("You have a maximum of alcohol drinks for this order");
                    }
                
                break;
            case "3":
                System.out.println("Enter number of fruits:");
                int numOfFruits = Integer.parseInt(scanner.nextLine());
                if (numOfFruits > BevShopInterface.MAX_FRUIT) {
                    System.out.println("You reached a maximum number of fruits");
                    numOfFruits = BevShopInterface.MAX_FRUIT;
                }
                System.out.println("Add protein? (true/false):");
                boolean addProtein = Boolean.parseBoolean(scanner.nextLine());
                bevShop.processSmoothieOrder(bevName, size, numOfFruits, addProtein);
                break;
            default:
                System.out.println("Invalid beverage choice.");
        }

        System.out.println("The current order of drinks is " + currentOrder.getTotalItems());
        System.out.println("The Total Price on the Order: $" + currentOrder.calcOrderTotal());
    }
}
