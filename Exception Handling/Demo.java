import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number: ");
        int a = sc.nextInt();

        System.out.println("Enter another number: ");
        int b = sc.nextInt();

        System.out.println("Division: " + a / b);

        sc.close();
    }
}