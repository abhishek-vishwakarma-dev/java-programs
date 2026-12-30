public class Demo6 {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try starts");

            try {
                System.out.println("Inner try starts");

                System.out.println(5 / 0);

                System.out.println("Inner try ends");
            } catch (NullPointerException e) {
                System.out.println("division by zero is not allowed");
            }
            System.out.println("Outer catch ends");
        } catch (ArithmeticException e) {
            System.out.println("Divide by zero is not allowed");
        }
    }
}
