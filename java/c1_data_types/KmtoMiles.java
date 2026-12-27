package c1_data_types;
import java.util.Scanner;
public class KmtoMiles {
    public static  void main(String[] args) {
        // Wap to convert Kilometers to miles using data types 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Distance in Kilometers: ");
        double km = sc.nextDouble();
        double miles = km / 1.609;
        System.out.println(km + " Kilometers is equal to " + miles + " Miles.");
        sc.close();
    }
}
