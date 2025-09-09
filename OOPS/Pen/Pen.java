package Pen;
class Pen {
    private String brand;
    private String color;
    private double price;
    private boolean isOpen;

    // Default Constructor
    public Pen() {
        this.brand = "Unknown";
        this.color = "Black";
        this.price = 0.0;
        this.isOpen = false;
    }

    // Parameterized Constructor
    public Pen(String brand, String color, double price) {
        this.brand = brand;
        this.color = color;
        this.price = price;
        this.isOpen = false;
    }

    // Getters and Setters
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isOpen() {
        return isOpen;
    }

    // Methods
    public void openCap() {
        isOpen = true;
        System.out.println(brand + " pen is now open.");
    }

    public void closeCap() {
        isOpen = false;
        System.out.println(brand + " pen is now closed.");
    }

    public void write(String text) {
        if (isOpen) {
            System.out.println("Writing in " + color + ": " + text);
        } else {
            System.out.println("Can't write! " + brand + " pen is closed.");
        }
    }

    @Override
    public String toString() {
        return "Pen [Brand=" + brand + ", Color=" + color + ", Price=" + price + "]";
    }
}
