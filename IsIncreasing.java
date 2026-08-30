import java.util.Scanner;

public class IsIncreasing{
   public static void main(String[] args){
   
   Scanner input = new Scanner(System.in);
   System.out.println("Enter integer(-1 to stop): ");
   int num = input.nextInt();
   
   int largest = num;
   int smallest = num; 
   int count = 1;
   int tempNum = num;
   boolean isIncreasing = true;
   
   
   if (num == -1){
       System.out.print("No Number Entered.");
   }
   
   while (num != -1){
       num = input.nextInt();
       
       if (num != -1){
           count++;
       
          if (num < smallest){
               smallest = num;
          }
          if (num > largest){
              largest = num;
          }
       
       if (num < tempNum){
          isIncreasing = false;
          break;
        }
   
       else{
          tempNum = num;
       }
     }
     }
     System.out.println("Total numbers :" + count);
     System.out.println("Largest :" + largest);
     System.out.println("Smallest :" + smallest);
     System.out.println("Strictly Increasing :" + isIncreasing);   
    }
   }
