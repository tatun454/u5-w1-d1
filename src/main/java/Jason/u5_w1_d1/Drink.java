package Jason.u5_w1_d1;

public class Drink extends MenuItem {
    private String size;
    private double alcoholPercentage;

    public Drink(String name, double price, int calories, String size, double alcoholPercentage) {
        super(name, price, calories);
        this.size = size;
        this.alcoholPercentage = alcoholPercentage;
    }

    @Override
    public String getMenuItemInfo() {
        String info = String.format("%-30s | Cal: %4d | Price: €%.2f",
                getName(), getCalories(), getPrice());
        if (size != null && !size.isEmpty()) {
            info += " (" + size + ")";
        }
        if (alcoholPercentage > 0) {
            info += " (" + alcoholPercentage + "%)";
        }
        return info;
    }
}