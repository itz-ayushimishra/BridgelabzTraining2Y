import java.util.Scanner;

public class StringLength {

    public static int findLength(String text) {
        int count = 0;

        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                return count;
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.next();

        System.out.println("Length without length(): " + findLength(text));
        System.out.println("Length using length(): " + text.length());

        input.close();
    }
}
