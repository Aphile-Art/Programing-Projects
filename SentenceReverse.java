import java.util.Scanner;

public class SentenceReverse {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        reverseSentence(sentence);
    }

    public static void reverseSentence(String sentence) {

        String[] words = sentence.split(" ");

        String lastWord = words[words.length - 1];

        char punctuation = ' ';

        if (lastWord.charAt(lastWord.length() - 1) == '!' ||
            lastWord.charAt(lastWord.length() - 1) == '?' ||
            lastWord.charAt(lastWord.length() - 1) == '.') {

            punctuation = lastWord.charAt(lastWord.length() - 1);

            lastWord = lastWord.substring(0, lastWord.length() - 1);

            words[words.length - 1] = lastWord;
        }

        System.out.print("Reversed sentence: ");

        for (int i = words.length - 1; i >= 0; i--) {

            System.out.print(words[i]);

            if (i > 0) {
                System.out.print(" ");
            }
        }

        if (punctuation != ' ') {
            System.out.print(punctuation);
        }
    }
}