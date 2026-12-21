
import java.util.*;

public class HotelTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double base = 0;

        if (room == 'S') {
            base = 2500;
        } else if (room == 'D') {
            base = 4000;
        } else if (room == 'U') {
            base = 7000;
        } else {
            System.out.println("Invalid Room Type");
            sc.close();
            return;
        }

        if (peak) {
            base = base + (base * 25 / 100);
        }

        if (weekend) {
            base = base + 500;
        }

        if (breakfast) {
            base = base + 350;
        }

        double total = base * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", base);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}
