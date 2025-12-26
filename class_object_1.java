  
  public class class_object_1 {
    // Attributes of the Fruit class
    private String name;
    private String color;
    private double weight;

    // Constructor to initialize a Fruit object
    public class_object_1(String name, String color, double weight) {
        this.name = name;
        this.color = color;
        this.weight = weight;
    }



    // Method to display information about the fruit
    public void displayInfo() {
        System.out.println("Fruit Name: " + name);
        System.out.println("Color: " + color);
        System.out.println("Weight: " + weight + " grams");
    }

    // Main method to create Fruit objects and display their information
    public static void main(String[] args) {
        // Creating Fruit objects
        class_object_1 apple = new class_object_1("Apple", "Red", 150.0);
        class_object_1 banana = new class_object_1("Banana", "Yellow", 120.0);

        // Displaying information about each fruit
        apple.displayInfo();
        System.out.println();
        banana.displayInfo();
    }
}
