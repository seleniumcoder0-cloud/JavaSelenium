import java.util.Scanner;
import java.io.File; // 1. Must import the actual Java File class
import java.io.FileNotFoundException;

public class ReadFile {
    public static void main(String[] args) {
//        try {
//            // 3. Create the actual Java File object
//            File myFile = new File("example.txt");
//
//            Scanner reader = new Scanner(myFile);
//            while (reader.hasNextLine()) {
//                String data = reader.nextLine();
//                System.out.println(data);
//            }
//            reader.close();
//        } catch (FileNotFoundException e) {
//            System.out.println("Error: The file 'example.txt' was not found.");
//        } catch (Exception e) {
//            System.out.println("An unexpected error occurred.");
//        }
//    }

    File myFile = new File("example.txt");
if (myFile.delete()) {
        System.out.println("Deleted the file: " + myFile.getName());
    } else {
        System.out.println("Failed to delete the file.");
    }
}
}