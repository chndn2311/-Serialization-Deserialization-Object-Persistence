
import java.io.*;

public class StudentPersistence {

    private static final String FILE_NAME = "student.ser";

    public static void main(String[] args) {

        // Create student object
        Student student = new Student(101, "Chandan", "chandan@email.com", "secret123");

        // -------- SERIALIZATION --------
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(student);
            System.out.println("Student object serialized successfully!\n");

        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }

        // -------- DESERIALIZATION --------
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            Student restoredStudent = (Student) ois.readObject();

            System.out.println("Student object deserialized successfully!\n");

            // Validate restored data
            if (restoredStudent.isValid()) {
                System.out.println("Restored Student Details:");
                System.out.println(restoredStudent);
            } else {
                System.out.println("Invalid student data after deserialization!");
            }

        } catch (IOException e) {
            System.out.println("Deserialization IO error: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        }
    }
}
