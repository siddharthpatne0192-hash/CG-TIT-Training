
import java.util.Scanner;

public class AccessRightsChecker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        int view = code & 1;
        int edit = code & 2;
        int delete = code & 4;

        System.out.println("Code " + code + " -> View: "
                + (view != 0 ? "Yes" : "No")
                + " | Edit: " + (edit != 0 ? "Yes" : "No")
                + " | Delete: " + (delete != 0 ? "Yes" : "No"));

        sc.close();
    }
}
