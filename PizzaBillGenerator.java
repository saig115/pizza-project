import java.util.Scanner;

class Pizza {
    protected int price;
    protected boolean extraCheese = false;
    protected boolean extraToppings = false;
    protected boolean takeAway = false;

    protected int extraCheesePrice = 100;
    protected int extraToppingsPrice = 150;
    protected int takeAwayPrice = 20;

    protected int basePizzaPrice;

    public Pizza(boolean veg) {

        if (veg) {
            this.price = 300;
        } else {
            this.price = 400;
        }

        basePizzaPrice = this.price;
    }

    public void addExtraCheese() {
        extraCheese = true;
        this.price = this.price + extraCheesePrice;
    }

    public void addExtraToppings() {
        extraToppings = true;
        this.price = this.price + extraToppingsPrice;
    }

    public void takeAway() {
        takeAway = true;
        this.price = this.price + takeAwayPrice;
    }

    public void getBill() {

        String bill = "";

        bill = bill + "Base Pizza Price: " + basePizzaPrice + "\n";

        if (extraCheese) {
            bill = bill + "Extra Cheese Added: " + extraCheesePrice + "\n";
        }

        if (extraToppings) {
            bill = bill + "Extra Toppings Added: " + extraToppingsPrice + "\n";
        }

        if (takeAway) {
            bill = bill + "Take Away Charges: " + takeAwayPrice + "\n";
        }

        bill = bill + "Total Bill: " + this.price;

        System.out.println("\n----- BILL -----");
        System.out.println(bill);
    }
}

class DeluxPizza extends Pizza {

    public DeluxPizza(boolean veg) {
        super(veg);

        super.addExtraCheese();
        super.addExtraToppings();
    }
}

public class PizzaBillGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("------ Welcome to Pizzamania ------");

        System.out.println("\nSelect Pizza:");
        System.out.println("1. Veg Pizza");
        System.out.println("2. Non-Veg Pizza");
        System.out.println("3. Deluxe Veg Pizza");
        System.out.println("4. Deluxe Non-Veg Pizza");

        System.out.print("\nEnter Choice: ");

        int choice = sc.nextInt();

        Pizza pizza = null;

        switch (choice) {

            case 1:
                pizza = new Pizza(true);
                break;

            case 2:
                pizza = new Pizza(false);
                break;

            case 3:
                pizza = new DeluxPizza(true);
                break;

            case 4:
                pizza = new DeluxPizza(false);
                break;

            default:
                System.out.println("Invalid Choice");
                System.exit(0);
        }

        // Extras only for normal pizzas
        if (choice == 1 || choice == 2) {

            System.out.print("\nDo you want Extra Cheese? (yes/no): ");
            String cheese = sc.next();

            if (cheese.equalsIgnoreCase("yes")) {
                pizza.addExtraCheese();
            }

            System.out.print("Do you want Extra Toppings? (yes/no): ");
            String topping = sc.next();

            if (topping.equalsIgnoreCase("yes")) {
                pizza.addExtraToppings();
            }
        }

        // Take Away
        System.out.print("Do you want Take Away? (yes/no): ");
        String takeaway = sc.next();

        if (takeaway.equalsIgnoreCase("yes")) {
            pizza.takeAway();
        }

        // Final Bill
        pizza.getBill();

        sc.close();
    }
}