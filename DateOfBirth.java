import java.util.Scanner;

public class DateOfBirth {

    public static void main(String args[]) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter ID number: ");
        String idNumber = input.nextLine();

        System.out.print("You were born on: " + displayBirthday(idNumber));
    }

    public static String displayBirthday(String idNumber) {

        String[] monthsArray = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        String year = idNumber.substring(0, 2);
        String monthNum = idNumber.substring(2, 4);
        String day = idNumber.substring(4, 6);

        int monthNumInt = Integer.valueOf(monthNum);
        int yearInt = Integer.valueOf(year);

        String monthName = monthsArray[monthNumInt - 1];

        if (yearInt > 26) {
            year = "19" + year;
        }
        else {
            year = "20" + year;
        }

        String dateOfBirth = day + " " + monthName + " " + year;

        return dateOfBirth;
    }
}