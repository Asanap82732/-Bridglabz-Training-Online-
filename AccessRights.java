import java.util.Scanner;

public class AccessRights {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        if ((code & 1) != 0) {
            System.out.print("View: Yes | ");
        } else {
            System.out.print("View: No | ");
        }

        if ((code & 2) != 0) {
            System.out.print("Edit: Yes | ");
        } else {
            System.out.print("Edit: No | ");
        }

        if ((code & 4) != 0) {
            System.out.println("Delete: Yes");
        } else {
            System.out.println("Delete: No");
        }

        sc.close();
    }
}