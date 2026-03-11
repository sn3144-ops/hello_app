public class HelloAppUC3 {
    public static void main(String[] args) {

        String name;

        // Check if command-line argument is provided
        if (args.length > 0) {
            name = args[0];   // Use the provided name
        } else {
            name = "World";   // Default value
        }

        // Display greeting
        System.out.println("Hello, " + name + "!");
    }
}