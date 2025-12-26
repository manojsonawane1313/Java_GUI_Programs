import java.util.Scanner;

class ScannerExample {
    public static void main(String[] args) {
        Scanner variable = new Scanner(System.in);
        System.out.println("Enter some number:");
        double input = variable.nextDouble();  // You can also use "int input = variable.nextInt();"
        
        System.out.println("The entered value is:");
        System.out.println(input);
        
        variable.close(); // Closing the Scanner object
    }
}
