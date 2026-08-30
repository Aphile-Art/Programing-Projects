import java.util.Scanner;

public class SortByShiftingArray{
   public static void main(String[] args){
   Scanner input = new Scanner(System.in);
   System.out.print("Enter the array size: ");
   int size = input.nextInt();
   
   int[] numbers = new int[size];
   
   for (int i = 0; i < numbers.length; i++){
       System.out.print("Enter element " + (i + 1) + ": ");
       numbers[i] = input.nextInt();
   }
   System.out.print("Original array: ");
   for (int i = 0; i < numbers.length; i++){
       System.out.print(numbers[i] + " ");
   }
   System.out.println();
   System.out.print("Shifted array: ");
   int firstNumber = numbers[0];
   
   for (int i = 0; i < numbers.length - 1; i++){
      numbers[i] = numbers[i + 1];
      System.out.print(numbers[i] + " ");
   }
   System.out.print(firstNumber);
   }
}
