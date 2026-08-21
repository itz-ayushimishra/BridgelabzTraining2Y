import java.util.Scanner;

public class StringCompare {
    public static boolean compareStrings(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = input.next();

        System.out.print("Enter second string: ");
        String second = input.next();

        boolean customResult = compareStrings(first, second);
        boolean builtInResult = first.equals(second);

        System.out.println("Using charAt(): " + customResult);
        System.out.println("Using equals(): " + builtInResult);
        System.out.println("Both results are same: " + (customResult == builtInResult));

        input.close();
    }
}
