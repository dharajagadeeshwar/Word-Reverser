import java.util.Scanner;

public class WordReverser {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the reversed sentence:");
        String input = sc.nextLine();

        // Split the sentence using non-letter characters
        String[] words = input.split("[^a-zA-Z]+");

        StringBuilder result = new StringBuilder();

        // Reverse each word
        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word);
            result.append(reversedWord.reverse()).append(" ");
        }

        // Display output
        System.out.println("Corrected sentence:");
        System.out.println(result.toString().trim());

        sc.close();
    }
}
