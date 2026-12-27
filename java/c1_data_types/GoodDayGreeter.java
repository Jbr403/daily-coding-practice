package c1_data_types;

import java.util.Scanner;
public class GoodDayGreeter {
    public static void main(String[] args) {
        // Wap to take user name as input and greet the user with good day message
        System.out.println("What is your name? ");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println("Hello! " + name + " Have a Good Day!");
        sc.close();
    }
}
