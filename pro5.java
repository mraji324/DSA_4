import java.util.*;

class pro5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read entire sentence from input
        String sentence = sc.nextLine();

        // Split into words
        String[] words = sentence.split(" ");

        // Print each word on a new line
        for (String w : words) {
            System.out.println(w);
        }
    }
}
