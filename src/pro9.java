import java.util.Scanner;

public class pro9 {
    public static void main(String[] args) {
        System.out.println("please enter numbers");
        Scanner input = new Scanner(System.in);
        int n1 = input.nextInt();
        int n2 = input.nextInt();
        int n3 = input.nextInt();
        int max=n1>=n2?(n1>=n3?n1:n3):n2>=n3?n2:n3;
        int min=n1<=n2?(n1<=n3?n1:n3):n2<=n3?n2:n3;
        System.out.println("min= " +min+""+','+"max= " +max);

    }
}