import java.util.Scanner;

public class ReverseString {
    public static String reverse(String text) {
        StringBuilder builder = new StringBuilder();
        builder.append(text);
        builder.reverse();
        return builder.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        System.out.println("Reversed string: " + reverse(text));
        input.close();
    }
}
