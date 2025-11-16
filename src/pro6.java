import java.util.Scanner;

public class pro6 {
    public static void main(String[] args) {
        System.out.println("please enter number of grade");
        Scanner input = new Scanner(System.in);
        char grade = input.next().charAt(0);
        char upp= Character.toUpperCase(grade);
        switch (upp)
        {
            case 'A':System.out.println("Marks are 80 or above");
            break;
            case 'B':System.out.println("Marks are 60 or above but less than 80");
            break;
            case 'C':System.out.println("Marks are 40 or above but less than 60");
            break;
            case 'F': System.out.println(" Marks are 40 or below");
            break;
            default:System.out.println("Invalid grade.");
            }
        }
}
