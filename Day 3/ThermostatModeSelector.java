
import java.util.Scanner;

public class ThermostatModeSelector {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Room Temperature: ");
        double temp = sc.nextDouble();

        switch (season) {

            case 'S':
                if (temp > 28) {
                    System.out.println("Mode: High Cool");
                } 
                else if (temp >= 23) {
                    System.out.println("Mode: Eco Cool");
                } 
                else {
                    System.out.println("Mode: Fan Only");
                }
                break;

            case 'W':
                if (temp < 16) {
                    System.out.println("Mode: High Heat");
                } 
                else if (temp <= 22) {
                    System.out.println("Mode: Eco Heat");
                } 
                else {
                    System.out.println("Mode: Fan Only");
                }
                break;

            default:
                System.out.println("Invalid Season");
        }

        sc.close();
    }
}
