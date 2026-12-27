package c1_data_types;
import java.util.Scanner;
public class CheckInteger {
    // Check whether the user input number is integer or not.
    public static void main(String[] ags) {
        System.out.println("Enter your number: ");
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.hasNextInt());
        sc.close();
    }
}
