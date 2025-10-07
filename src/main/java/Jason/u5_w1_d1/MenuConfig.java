package Jason.u5_w1_d1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.awt.*;
import java.util.List;
import java.util.Arrays;
@Configuration
public class MenuConfig {
    // --- Beans Toppings ---
    @Bean
    public topping cheese() {
        return new topping("Cheese", 0.69, 92);
    }

    @Bean
    public topping ham() {
        return new topping("Ham", 0.99, 35);
    }

    @Bean
    public topping salami() {
        return new topping("Salami", 0.99, 86);
    }

    @Bean
    public topping pineapple() {
        return new topping("Pineapple", 0.79, 24);
    }

    // Lista di tutti i Toppings
    @Bean
    public List<topping> availableToppings(topping cheese, topping ham, topping salami, topping pineapple) {
        return Arrays.asList(cheese, ham, salami, pineapple);
    }

    // --- Beans Pizze ---

    @Bean
    public Pizza pizzaMargherita() {
        // Base: 0 topping aggiuntivi
        return new Pizza("Pizza Margherita", Arrays.asList(), "tomato, cheese", false);
    }

    @Bean
    public Pizza hawaiianPizza(topping ham, topping pineapple) {
        // Spring inietta i topping necessari
        List<topping> toppings = Arrays.asList(ham, pineapple);
        return new Pizza("Hawaiian Pizza", toppings, "tomato, cheese, ham, pineapple", false);
    }

    @Bean
    public Pizza salamiPizza(topping salami) {
        List<topping> toppings = Arrays.asList(salami);
        return new Pizza("Salami Pizza", toppings, "tomato, cheese, salami", false);
    }

    // Opzionale: Pizza XL
    @Bean
    public Pizza salamiPizzaXl(topping salami) {
        List<topping> toppings = Arrays.asList(salami);
        return new Pizza("Salami Pizza", toppings, "tomato, cheese, salami", true);
    }

    @Bean
    public List<Pizza> allPizzas(Pizza pizzaMargherita, Pizza hawaiianPizza, Pizza salamiPizza, Pizza salamiPizzaXl) {
        return Arrays.asList(pizzaMargherita, hawaiianPizza, salamiPizza, salamiPizzaXl);
    }

    // --- Beans Drinks ---

    @Bean
    public Drink lemonade() {
        return new Drink("Lemonade", 1.29, 128, "0.33l", 0.0);
    }

    @Bean
    public Drink water() {
        return new Drink("Water", 1.29, 0, "0.5l", 0.0);
    }

    @Bean
    public Drink wine() {
        return new Drink("Wine", 7.49, 607, "0.75l", 13.0);
    }

    @Bean
    public List<Drink> allDrinks(Drink lemonade, Drink water, Drink wine) {
        return Arrays.asList(lemonade, water, wine);
    }


    @Bean
    public menu menu(List<Pizza> allPizzas, List<Drink> allDrinks, List<topping> availableToppings) {
        // inietta tutte le liste di Beans
        return new menu(allPizzas, allDrinks, availableToppings);
    }
}