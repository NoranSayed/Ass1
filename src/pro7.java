import java.util.Scanner;

public class pro7 {
    public static void main(String[] args) {
        System.out.println("please enter weight of the watermelon");
        Scanner input = new Scanner(System.in);
        int weight = input.nextInt();
        if (weight % 2 == 0 && weight>2) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
