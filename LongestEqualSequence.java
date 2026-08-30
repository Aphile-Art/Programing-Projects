import java.util.Scanner;

public class LongestEqualSequence {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter value " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        int longestLength = 0;
        int longestStart = -1;
        int longestEnd = -1;

        for (int i = 1; i < numbers.length - 1; i++) {

            if (numbers[i] == numbers[i - 1]) {
                continue;
            }

            int start = i;

            int end = i;

            while (end + 1 < numbers.length &&
                   numbers[end + 1] == numbers[start]) {
                end++;
            }

            int length = end - start + 1;

            if (length >= 2) {

                if (numbers[start - 1] < numbers[start] &&
                    end + 1 < numbers.length &&
                    numbers[end + 1] < numbers[start]) {

                    if (length > longestLength) {
                        longestLength = length;
                        longestStart = start;
                        longestEnd = end;
                    }
                }
            }

            i = end;
        }

        if (longestLength == 0) {
            System.out.println("No valid sequence was found.");
        }
        else {
            System.out.println("Start index: " + longestStart);
            System.out.println("End index: " + longestEnd);
            System.out.println("Length of longest sequence: " + longestLength);
        }

    }
}