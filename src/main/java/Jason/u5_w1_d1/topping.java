package Jason.u5_w1_d1;

public class topping {
    private String name;
    private double price;
    private int calories;

    public topping(String name, double price, int calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
    }

    // Getters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getCalories() { return calories; }
}