package c1_data_types;
// Wap to find the sum of three numbers in Java.

import java.util.Scanner;
public class SumNum {
    public static void main(String[] args) {
    int a = 5;
    int b = 10;
    int c = 15;
    int sum = a + b + c;
    System.out.println("The sum of a, b, and c is: " + sum);
    
// By using Scanner class to take input from user
   
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number:");
    Long firstNum = sc.nextLong();
    System.out.println("Enter the Second Number: ");
    Long secondNum = sc.nextLong();
    System.out.println("Enter the Third Numeber:");
    Long thirdNum = sc.nextLong();
    System.out.println("The sum of the three numbers is : "+ (firstNum + secondNum + thirdNum));
    sc.close();
    }

}
