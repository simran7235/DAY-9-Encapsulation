interface Discountable {
    void applyDiscount(double discountPercent);

    String getDiscountDetails();
}

abstract class FoodItem {
    private String itemName;
    private double price;
    private int quantity;

    public FoodItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void getItemDetails() {
        System.out.println("Item: " + itemName + ", Price: " + price + ", Quantity: " + quantity);
    }

    public abstract double calculateTotalPrice();
}

class VegItem extends FoodItem implements Discountable {
    private double discountApplied = 0;

    public VegItem(String itemName, double price, int quantity) {
        super(itemName, price, quantity);
    }

    @Override
    public double calculateTotalPrice() {
        double total = getPrice() * getQuantity();
        return total - discountApplied;
    }

    @Override
    public void applyDiscount(double discountPercent) {
        discountApplied = (getPrice() * getQuantity() * discountPercent) / 100;
    }

    @Override
    public String getDiscountDetails() {
        return "Discount applied on Veg Item: " + discountApplied;
    }
}

class NonVegItem extends FoodItem implements Discountable {
    private double discountApplied = 0;
    private double nonVegCharge = 50;

    public NonVegItem(String itemName, double price, int quantity) {
        super(itemName, price, quantity);
    }

    @Override
    public double calculateTotalPrice() {
        double total = (getPrice() * getQuantity()) + nonVegCharge;
        return total - discountApplied;
    }

    @Override
    public void applyDiscount(double discountPercent) {
        discountApplied = ((getPrice() * getQuantity()) + nonVegCharge) * discountPercent / 100;
    }

    @Override
    public String getDiscountDetails() {
        return "Discount applied on Non-Veg Item: " + discountApplied;
    }
}

public class OnlineFoodDeliverySystem {
    public static void processOrder(FoodItem item, double discountPercent) {
        item.getItemDetails();
        if (item instanceof Discountable) {
            Discountable discountable = (Discountable) item;
            discountable.applyDiscount(discountPercent);
            System.out.println(discountable.getDiscountDetails());
        }

        System.out.println("Total Price after discount: " + item.calculateTotalPrice());
        System.out.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        FoodItem veg = new VegItem("Paneer Butter Masala", 200, 2);
        FoodItem nonVeg = new NonVegItem("Chicken Biryani", 300, 1);
        processOrder(veg, 10);
        processOrder(nonVeg, 15);
    }
}
