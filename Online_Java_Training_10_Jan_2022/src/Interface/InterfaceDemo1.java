package Interface;

//Step 1: Define the Interface
interface shape {

 // Interface variables (public static final by default)
 int length = 10;
 int width = 20;

 // Abstract methods (must be implemented by any implementing class)
 public abstract void circle(); // explicitly abstract
 public void circle1();         // implicitly abstract

 // Default method (Java 8+)
 default void square() {
     System.out.println("This is square... (default method in interface)");
 }

 // Static method (Java 8+)
 static void rectangle() {
     System.out.println("This is rectangle... (static method in interface)");
 }
}

//Step 2: Create class that implements the interface
public class InterfaceDemo1 implements shape {

 // Implement abstract method 'circle'
 @Override
 public void circle() {
     System.out.println("This is circle... (implemented abstract method)");
 }

 // Implement abstract method 'circle1'
 @Override
 public void circle1() {
     System.out.println("This is circle1... (implemented abstract method)");
 }

 // Step 3: Main method to run the program
 public static void main(String[] args) {
     // Create object of InterfaceDemo
     InterfaceDemo1 obj = new InterfaceDemo1();

     // Call abstract method implementations
     obj.circle();   // Output from implemented method
     obj.circle1();  // Output from implemented method

     // Call default method from interface
     obj.square();   // Output from default method in interface

     // Call static method from interface (using interface name)
     shape.rectangle(); // Output from static method in interface
 }
}
