import java.util.Scanner;
public class roman {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("\nPlease enter a number from 1 - 10: ");
        int numInput = sc.nextInt();

        switch (numInput){
            case 1:
                System.out.println("\nYou entered 1. Roman numeral is: I");
                break;
            case 2:
                System.out.println("\nYou entered 2. Roman numeral is: II");
                break;
            case 3:
                System.out.println("\nYou entered 3. Roman numeral is III");
                break;
            case 4:
                System.out.println("\nYou entered 4. Roman numeral is IV");
                break;
            case 5:
                System.out.println("\nYou entered 5. Roman numeral is V");
                break;

            case 6:
                System.out.println("\nYou entered 6. Roman numeral is VI");
                break;

            case 7:
                System.out.println("\nYou entered 7. Roman numeral is VII");
                break;

            case 8:
                System.out.println("\nYou entered 8. Roman numeral is VIII");
                break;

            case 9:
                System.out.println("\nYou entered 9. Roman numeral is IX");
                break;

            case 10:
                System.out.println("\nYou entered 10. Roman numeral is X");
                break;

            default:
                System.out.println("\nInvalid number. Please enter a number between 1 and 10.");
                break;
        }

    }

}
