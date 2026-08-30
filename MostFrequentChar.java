import java.util.Scanner;

public class MostFrequentChar {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        sentence = sentence.toLowerCase();

        System.out.print("Most frequent character(s): ");
        System.out.println(mostFrequentChar(sentence));
    }

    public static String mostFrequentChar(String sentence) {

        String mostFrequent = "";
        int highestCount = 0;

        for (int i = 0; i < sentence.length(); i++) {

            char current = sentence.charAt(i);

         
            if (!Character.isLetter(current)) {
                continue;
            }

            int count = 0;

            for (int j = 0; j < sentence.length(); j++) {

                if (current == sentence.charAt(j)) {
                    count++;
                }
            }

            if (count > highestCount) {

                mostFrequent = "\"" + current + "\"";
                highestCount = count;
            }

            else if (count == highestCount &&
                     !mostFrequent.contains("\"" + current + "\"")) {

                mostFrequent = mostFrequent + " \"" + current + "\"";
            }
        }

        return mostFrequent;
    }
}