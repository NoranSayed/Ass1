import java.util.Scanner;

public class pro13 {
    public static void main(String[] args) {
        System.out.println("please enter  numbers");
        Scanner input = new Scanner(System.in);
        double Radius = input.nextDouble();
        double Area = Math.PI * Radius * Radius;
        System.out.println(Area);
    }
}