import java.util.Scanner;

public class BufferConcatenate {
    public static String concatenate(String[] strings) {
        StringBuffer buffer = new StringBuffer();

        for (String text : strings) {
            buffer.append(text);
        }

        return buffer.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of strings: ");
        int n = input.nextInt();
        input.nextLine();

        String[] strings = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("String " + (i + 1) + ": ");
            strings[i] = input.nextLine();
        }

        System.out.println("Concatenated string: " + concatenate(strings));
        input.close();
    }
}
