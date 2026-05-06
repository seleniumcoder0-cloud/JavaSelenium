import java.io.*;

// Must use Serializable interface
class Students implements Serializable {
    int id;
    String name;
    Students(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class WriteFileExample {
    public static void main(String[] args) {
        Students s1 = new Students(101, "Kiran");

        try {
            // --- SERIALIZATION ---
            FileOutputStream fos = new FileOutputStream("student.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(s1);
            oos.close();
            System.out.println("Object state saved to file.");

            // --- DESERIALIZATION ---
            FileInputStream fis = new FileInputStream("student.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Students sRetrieved = (Students) ois.readObject();
            System.out.println("Retrieved Student: " + sRetrieved.id);
            ois.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
