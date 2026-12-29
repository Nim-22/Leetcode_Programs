import java.util.Scanner;

public class addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers to add:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Sum:"+(a+b));
        sc.close();
    }
}
