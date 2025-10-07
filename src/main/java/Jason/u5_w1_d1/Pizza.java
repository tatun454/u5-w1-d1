package Jason.u5_w1_d1;

import java.util.List;

public class Pizza extends MenuItem {
    // Costanti  base Margherita
    public static final double BASE_PRICE = 4.99;
    public static final int BASE_CALORIES = 1104;

    private List<topping> toppings;
    private String ingredientsDescription;
    private boolean isXl;

    public Pizza(String name, List<topping> toppings, String ingredientsDescription, boolean isXl) {
        //  base Margherita
        super(name, BASE_PRICE, BASE_CALORIES);
        this.toppings = toppings;
        this.ingredientsDescription = ingredientsDescription;
        this.isXl = isXl;


        calculateFinalPriceAndCalories();

        // maggiorazione XL
        if (isXl) {
            // +50% sul prezzo e +20% sulle calorie
            this.price *= 1.50;
            this.calories *= 1.20;
        }
    }

    private void calculateFinalPriceAndCalories() {
        // Aggiunge i valori di tutti i topping
        for (topping t : toppings) {
            this.price += t.getPrice();
            this.calories += t.getCalories();
        }
    }

    @Override
    public String getMenuItemInfo() {
        String size = isXl ? " (XL)" : "";
        return String.format("%-30s%s (%s) | Cal: %4d | Price: €%.2f",
                getName(), size, ingredientsDescription, getCalories(), getPrice());
    }
}