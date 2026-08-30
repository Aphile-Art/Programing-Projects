import java.util.Scanner;

public class Doublin{
   public static void main(String[] args){
   
   Scanner input = new Scanner(System.in);
   System.out.print("Enter a word: ");
   String word = input.nextLine().toLowerCase();
   
   boolean isDoublin = true;
   
   for (int i = 0; i < word.length(); i++){
       char current = word.charAt(i);
       
       int count = 0;
       
       for (int j = 0; j < word.length(); j++){
           if (current == word.charAt(j)){
               count++;
           }
       }
       if (count != 2){
          isDoublin = false;
          break;
          }
           
   }
   if (isDoublin){
      System.out.print("The word "+ word + " is Doublin.");
   }
   else{
      System.out.print("The word " + word + " is not a Doublin.");
   }
   }
}