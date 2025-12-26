class Fruit {
    public String fruit;
    public String colour;
    public String size;

    public Fruit(String fruit, String colour, String size) {
        this.fruit = fruit;
        this.colour = colour;
        this.size = size;
    }

    public void display() {
        System.out.println("Fruit name is: " + fruit);
        System.out.println("Fruit colour is: " + colour);
        System.out.println("Fruit size is: " + size);
        System.out.println("");
    }
}

class Pen extends Fruit {
    public String type;

    // Constructor to initialize the fields of Pen and Fruit
    public Pen(String fruit, String colour, String size, String type) {
        super(fruit, colour, size); // Call the Fruit constructor
        this.type = type;
    }

    // Overriding the display method
    @Override
    public void display() {
        // Displaying Pen-specific fields
        System.out.println("Pen colour is: " + this.colour);
        System.out.println("Pen type is: " + this.type);
        
        // Displaying the inherited fields from Fruit
        System.out.println("Base fruit name is: " + this.fruit);
        System.out.println("Base fruit colour is: " + this.colour);
        System.out.println("Base fruit size is: " + this.size);
    }
}

public class ClassObjectInheritance {
    public static void main(String[] args) {
        // Create a Fruit object
        Fruit object1 = new Fruit("Mango", "Orange", "Small");
        object1.display();

        // Create a Pen object
        Pen pen = new Pen("Banana", "Yellow", "Large", "Ball Pen");
        pen.display();
    }
}
