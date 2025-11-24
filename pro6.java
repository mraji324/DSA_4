import java.util.Scanner;

public class pro6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.println("Enter a string:");
        String input = sc.nextLine();

        // Convert string to char array
        char[] chars = input.toCharArray();

        // Linear search to find 'a' and replace with '0'
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == 'a') {
                chars[i] = '0';
            }
        }

        // Convert char array back to string
        String result = new String(chars);

        System.out.println("Modified string:");
        System.out.println(result);
    }
}
