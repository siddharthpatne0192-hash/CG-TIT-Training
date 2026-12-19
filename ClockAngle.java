
import java.util.Scanner;

public class ClockAngle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour (0-23): ");
        int hour = sc.nextInt();

        System.out.print("Enter minute (0-59): ");
        int minute = sc.nextInt();

        // Validate input
        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid Time");
            return;
        }

        // Calculate hand positions
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        // Calculate difference
        double angle = Math.abs(hourAngle - minuteAngle);

        // Find smaller angle
        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute
                           + " -> " + angle + " degrees");

        sc.close();
    }
}
