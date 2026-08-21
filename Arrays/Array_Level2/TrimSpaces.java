import java.util.Scanner;

public class TrimSpaces {

    public static int[] findTrimIndexes(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[] {start, end + 1};
    }

    public static String createSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String first, String second) {
        int index = 0;

        while (true) {
            try {
                char a = first.charAt(index);
                char b = second.charAt(index);

                if (a != b) {
                    return false;
                }

                index++;
            } catch (StringIndexOutOfBoundsException e) {
                try {
                    first.charAt(index);
                    return false;
                } catch (StringIndexOutOfBoundsException e1) {
                    try {
                        second.charAt(index);
                        return false;
                    } catch (StringIndexOutOfBoundsException e2) {
                        return true;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text with leading/trailing spaces: ");
        String text = input.nextLine();

        int[] indexes = findTrimIndexes(text);
        String customTrimmed = createSubstring(text, indexes[0], indexes[1]);
        String builtInTrimmed = text.trim();

        System.out.println("Custom trim: \"" + customTrimmed + "\"");
        System.out.println("Built-in trim: \"" + builtInTrimmed + "\"");
        System.out.println("Both results match: "
                + compareStrings(customTrimmed, builtInTrimmed));

        input.close();
    }
}
