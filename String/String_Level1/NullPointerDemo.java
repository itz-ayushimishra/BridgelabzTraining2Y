public class NullPointerDemo {
    public static void generateException() {
        String text = null;
        System.out.println(text.length());
    }

    public static void handleException() {
        String text = null;

        try {
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled: " + e);
        }
    }

    public static void main(String[] args) {
        System.out.println("Generating NullPointerException:");

        try {
            generateException();
        } catch (NullPointerException e) {
            System.out.println("Exception generated: " + e);
        }

        System.out.println("\nHandling NullPointerException:");
        handleException();
    }
}
