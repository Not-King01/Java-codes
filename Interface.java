import java.io.*;

// Student class implementing Serializable
class Student implements Serializable {
    private static final long serialVersionUID = 1L; // Unique ID for Serializable class

    private int studentId;
    private String studentName;

    // Constructor to initialize Student object
    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    // Getters for Student fields
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    // Override toString() method to provide a string representation of Student
    @Override
    public String toString() {
        return "Student_ID: " + studentId + ", Student_Name: " + studentName;
    }
}

// Main class to demonstrate Serialization and Deserialization
public class Interface {

    // Method to serialize a Student object to a file
    public static void serializeStudent(Student student, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(student);
            System.out.println("Student object serialized to " + filename);
        } catch (IOException e) {
            System.out.println("Error during serialization: " + e.getMessage());
        }
    }

    // Method to deserialize a Student object from a file
    public static Student deserializeStudent(String filename) {
        Student student = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            student = (Student) ois.readObject();
            System.out.println("Student object deserialized from " + filename);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error during deserialization: " + e.getMessage());
        }
        return student;
    }

    // Main method to run the demo
    public static void main(String[] args) {
        // Define file path
        String filename = "student.ser";

        // Create a Student object
        Student student = new Student(1, "John Doe");

        // Serialize the Student object
        serializeStudent(student, filename);

        // Deserialize the Student object
        Student deserializedStudent = deserializeStudent(filename);

        // Print the deserialized Student object
        if (deserializedStudent != null) {
            System.out.println("Deserialized Student: " + deserializedStudent);
        }
    }
}
