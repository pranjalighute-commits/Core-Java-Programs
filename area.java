import java.util.Scanner;
class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextDouble();
        double pi = 3.14;
        System.out.println("Area of a circle is: " + (pi * radius * radius));    
    }
}
