
import java.io.Serializable;

public class Student implements Serializable {

    // Important for version control of serialized objects
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String email;

    // Sensitive data (won't be saved)
    private transient String password;

    public Student(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Validation method after deserialization
    public boolean isValid() {
        return id > 0 && name != null && !name.isEmpty()
                && email != null && email.contains("@");
    }

    @Override
    public String toString() {
        return "Student ID: " + id
                + "\nName: " + name
                + "\nEmail: " + email
                + "\nPassword (transient): " + password;
    }
}
