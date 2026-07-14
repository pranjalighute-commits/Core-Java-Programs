import java.util.*;
class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first no.");
        double a = sc.nextDouble();

        System.out.println("Enter second no.");
        double b = sc.nextDouble();

        System.out.println("Enter operator");
        char choice = sc.next().charAt(0);

        if(choice == '+') {
            System.out.println( a + b );

        } else if(choice == '-') {
            System.out.println( a - b );

        } else if(choice == '*') {
            System.out.println( a * b);

        } else if(choice == '%') {
            System.out.println( a % b );

        } else {
            System.out.println("invalid operator");
        }
        
    }
}