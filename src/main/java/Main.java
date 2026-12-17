import zero.ui.Label;
import zero.App;

public class Main extends App {
    @Override public void settings() { padding(20); }

    public void setup() {
        var greeting = new Label("Hello, world!");
        show(greeting);
    }
    public static void main(String[] args) { launch(args); }
}

//Plan (Ideas but don't know if can code all): 
// Shopping for dinner ingredients at a supermarket and then opening own diner 
// 1. Seats 
// - Seat customers down at an open seat 
// 2. Customers
// - Varies by age and animal type or character type (cats, dogs, bunnies, and VIP customers have a crown on them; they tip 100% more)
// - Use ArrayList to store (they will line up and depending how busy the diner is the customers can increase)
// 3. Food
// -  Base ingredients: Broccoli, Carrots, Bag of rice, beef, lettuce, 
// - Toppings: Salt, Pepper, Sugar, Ketchup, Mustard 
// 4. Player store
// - Upgrades to spend on including, higher money capacity, VIP customers, holiday rushes, more tips, unlock new ingredients
// 5. Recipes
// Cook new ingredient combinations to unluck new recipes
// 6. Money 
// Earns the amount earned at the end of the day permanently after deductions
