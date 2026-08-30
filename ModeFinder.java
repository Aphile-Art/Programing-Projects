import java.util.Scanner;

public class ModeFinder{
   public static void main(String[] args){
   Scanner input = new Scanner(System.in);
   System.out.print("Enter array size: ");
   int size = input.nextInt();
   
   int[] numbers = new int[size];
   int noInMode = 1;
   
   for (int i = 0; i < numbers.length; i++){
       System.out.print("Enter element " + (i + 1) + ": ");
       numbers[i]= input.nextInt();
   }
   int mode = numbers[0];
   
   for (int i = 0; i < numbers.length; i++){
       int current = numbers[i];
       int count = 0;
       for (int p = 0; p < numbers.length; p++){
       
           if (current == numbers[p]){
               count++;
           }
       }
       if (count > noInMode){
           mode = numbers[i];
           noInMode = count;
       }
       else if (count == noInMode){
           if (numbers[i] < mode){
               mode = numbers[i];
           }
       }
   }
   System.out.print("Mode: " + mode);
}
}