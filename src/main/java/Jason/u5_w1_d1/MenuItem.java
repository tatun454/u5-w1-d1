package Jason.u5_w1_d1;


public abstract class MenuItem {
    private String name;
    protected double price;
    protected int calories;

    public MenuItem(String name, double price, int calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
    }

    // Getters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getCalories() { return calories; }

    public abstract String getMenuItemInfo();
}