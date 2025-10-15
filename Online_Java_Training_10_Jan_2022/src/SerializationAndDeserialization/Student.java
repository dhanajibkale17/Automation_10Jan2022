package SerializationAndDeserialization;

import java.io.*;

class Student implements Serializable {
    int id;
    String name;

    // Constructor
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

