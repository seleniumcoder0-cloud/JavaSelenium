package c;

public class ExecutionEngine {
    public static void main(String[] args) {
        // Testing Abstraction & Multiple Inheritance
        SmartPhone myPhone = new SmartPhone();
        myPhone.basicFunction();
        myPhone.takePhoto();
        myPhone.playMusic();

        System.out.println("---------------------------");

        // Testing Serialization Concept (Data check)
        UserProfile user = new UserProfile("admin_user", "admin@test.com", "Secret@123");
        System.out.println("Before Serialization: " + user);
        // Note: After deserialization, user.password would be 'null'

        System.out.println("---------------------------");

        // Testing Diamond Problem Resolution
        SystemController controller = new SystemController();
        controller.start();
    }
}
