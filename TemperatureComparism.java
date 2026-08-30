import java.util.Scanner;

public class TemperatureComparism{
   public static void main(String[] args){
   Scanner input = new Scanner(System.in);
   System.out.print("How many days? ");
   int days = input.nextInt();
   
   double[] temperatures = new double[days];
   double sum = 0;
   int countAbove = 0;
   int onDayH = 0;
   int onDayL = 0;
   
   for (int i = 0; i < temperatures.length; i++){
       System.out.print("Enter temperature for day" + (i + 1) + ": ");
       temperatures[i] = input.nextDouble();
       sum = sum + temperatures[i];
   }
   double highest = temperatures[0]; 
   double lowest = temperatures[0];

   for (int j = 0; j < temperatures.length; j++){
       double current = temperatures[j];
       if (current > highest){
           highest = current;
           onDayH = j + 1;
       }
       if (current < lowest){
           lowest = current;
           onDayL = j + 1;
       }
   }
   double average = sum / days;
   
   for (int i = 0; i < temperatures.length; i++){
       double current = temperatures[i];
       if (current > average){
           countAbove++;
       }
   }
   System.out.println("Average temperature: " + average);
   System.out.println("Days above average: " + countAbove);
   System.out.println("Highest temperature: " + highest + " on day " + onDayH);
   System.out.println("Lowest temperature: " + lowest + " on day "+ onDayL);
   }
}