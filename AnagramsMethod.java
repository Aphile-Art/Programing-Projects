import java.util.Scanner;

public class AnagramsMethod {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String word1 = input.nextLine().toLowerCase();

        System.out.print("Enter the second string: ");
        String word2 = input.nextLine().toLowerCase();

        boolean result = isAnagram(word1, word2);

        if (result) {
            System.out.print(word1 + " and " + word2 + " are Anagrams.");
        }
        else {
            System.out.print(word1 + " and " + word2 + " are not Anagrams.");
        }
    }

    public static boolean isAnagram(String word1, String word2) {

        if (word1.length() != word2.length()) {
            return false;
        }

        boolean isAnagram = true;

        for (int i = 0; i < word1.length(); i++) {

            char current = word1.charAt(i);

            int count1 = 0;
            int count2 = 0;
            
            for (int j = 0; j < word1.length(); j++) {
                if (current == word1.charAt(j)) {
                    count1++;
                }
            }

            for (int j = 0; j < word2.length(); j++) {
                if (current == word2.charAt(j)) {
                    count2++;
                }
            }

            if (count1 != count2) {
                isAnagram = false;
                break;
            }
        }

        return isAnagram;
    }
}