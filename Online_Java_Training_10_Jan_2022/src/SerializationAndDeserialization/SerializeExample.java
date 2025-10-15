package SerializationAndDeserialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializeExample {
    public static void main(String[] args) {
        
    	Student s1 = new Student(101, "Alice");

        try {
            // Saving object to file
            FileOutputStream fileOut = new FileOutputStream("student.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);

            out.writeObject(s1);
            out.close();
            fileOut.close();

            System.out.println("Object serialized successfully.");
        } catch (IOException i) {
            i.printStackTrace();
        }
    }
}

