public class ModuleDemo {

    static class Utility {
        static void greet() {
            System.out.println("Hello from Utility Module");
        }
    }

    public static void main(String[] args) {
        Utility.greet();
    }
}