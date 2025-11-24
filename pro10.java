import java.util.Scanner;

public class pro10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.println("Enter a string:");
        String input = sc.nextLine();

        // Input word to search
        System.out.println("Enter word to find:");
        String target = sc.nextLine();

        // Split string into words
        String[] words = input.split(" ");

        boolean found = false;

        // Linear search for the target word
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(target)) {
                System.out.println("Word '" + target + "' found at position: " + i);
                found = true;
                break; // remove break if you want to find all occurrences
            }
        }

        if (!found) {
            System.out.println("Word '" + target + "' not found in the string.");
        }
    }
}
