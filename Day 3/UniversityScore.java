
import java.util.Scanner;

public class UniversityScore {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Subject 1 Marks: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Subject 2 Marks: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Subject 3 Marks: ");
        int m3 = sc.nextInt();

        int total = m1 + m2 + m3;

        double percentage = (total / 300.0) * 100;
        double score = percentage / 10.0;

        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.printf("10-Point Score: %.2f%n", score);
        System.out.println("Ending Standing: " + standing);

        sc.close();
    }
}
