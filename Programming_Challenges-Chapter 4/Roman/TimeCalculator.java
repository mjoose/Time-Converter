import java.util.Scanner;

public class TimeCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int seconds_remainder = 0;
        int minutes_remainder = 0;
        int hours_remainder = 0;
        int days_remainder = 0;

        System.out.println("\nEnter a number of seconds elapsed: ");
        int time = sc.nextInt();

        sc.close();

        if(time >= 0 && time < 60){
            System.out.println("Current time elapsed: " + time + " seconds");
        }
        else if(time >= 60 && time < 3600){
            minutes_remainder = time / 60;
            seconds_remainder = time % 60;
            System.out.println("\nCurrent time elapsed: " + minutes_remainder + " minutes, and " +
                    seconds_remainder + " seconds.");
        }
        else if(time >= 3600  && time < 86400){
            hours_remainder = time / 3600;
            minutes_remainder = (time % 3600) / 60;
            seconds_remainder = time % 60;
            System.out.println("\nCurrent time elapsed: " + hours_remainder + " hours, " +
                    minutes_remainder + " minutes, and " + seconds_remainder  + " seconds.");
        }
        else if(time >= 86400){
            days_remainder = time / 86400;
            hours_remainder = (time % 86400) / 3600;
            minutes_remainder = ((time % 86400) % 3600 / 60);
            seconds_remainder = time % 60;

            System.out.println("\nCurrent time elapsed: " + days_remainder + " days, " +
                            hours_remainder + " hours, " + minutes_remainder  + " minutes, and "
                            + seconds_remainder + " seconds");
        }
        else{
            System.out.println("Invalid input. Please enter a positive number greater than or equal to 0.");
        }

    }
}
