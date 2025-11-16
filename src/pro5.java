import java.util.Scanner;

public class pro5 {
    public static void main(String[] args) {
        System.out.println("please enter the number ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        if (num >= 0) {
            System.out.println("The number is positive");
        }
        else {
            System.out.println("The number is negative");
        }
    }
}