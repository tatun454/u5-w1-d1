package Jason.u5_w1_d1;

import java.util.List;

public class menu {
    private List<Pizza> pizzas;
    private List<Drink> drinks;
    private List<topping> toppings;

    // Costruttore per l'iniezione delle liste da Spring
    public menu(List<Pizza> pizzas, List<Drink> drinks, List<topping> toppings) {
        this.pizzas = pizzas;
        this.drinks = drinks;
        this.toppings = toppings;
    }

    public void printMenu() {
        System.out.println("==================================================");
        System.out.println("                Menù Pizzeria");
        System.out.println("==================================================");

        // --- Sezione Pizze ---
        System.out.println("\n## PIZZAS");
        System.out.println("--------------------------------------------------");
        pizzas.forEach(p -> System.out.println(p.getMenuItemInfo()));

        // --- Sezione Bevande ---
        System.out.println("\n## DRINKS");
        System.out.println("--------------------------------------------------");
        drinks.forEach(d -> System.out.println(d.getMenuItemInfo()));

        // --- Sezione Toppings ---
        System.out.println("\n## TOPPINGS AGGIUNTIVI (costo per aggiunta)");
        System.out.println("--------------------------------------------------");
        toppings.forEach(t -> System.out.printf("%-15s | Cal: %4d | Price: €%.2f%n",
                t.getName(), t.getCalories(), t.getPrice()));

        System.out.println("==================================================");
    }
}