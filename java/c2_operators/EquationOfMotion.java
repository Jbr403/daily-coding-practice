package c2_operators;
import java.util.Scanner;
public class EquationOfMotion {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter v: ");
        float v = sc.nextFloat();
        System.out.println("Enter u: ");
        float u = sc.nextFloat();
        System.out.println("Enter a: ");
        float a = sc.nextFloat();
        System.out.println("Enter s: ");
        float s = sc.nextFloat();

        float ans = (v*v - u*u) / (2*a*s);
        System.out.println("Answer of this Expression is: " + ans);
        sc.close();

    }

}
