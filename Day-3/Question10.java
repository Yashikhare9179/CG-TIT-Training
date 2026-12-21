import java.util.Scanner;

public class Code10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        if ((code & 1) != 0) {
            System.out.print("View: Yes");
        } else {
            System.out.print("View: No");
        }

        if ((code & 2) != 0) {
            System.out.print(" | Edit: Yes");
        } else {
            System.out.print(" | Edit: No");
        }

        if ((code & 4) != 0) {
            System.out.print(" | Delete: Yes");
        } else {
            System.out.print(" | Delete: No");
        }

        sc.close();
    }
}
