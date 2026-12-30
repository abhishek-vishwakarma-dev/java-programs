public class Demo5 {
    public static void main(String[] args) {
        // Inner try handle its own exception
        try {
            System.out.println("Outer try starts");
            try {
                System.out.println("Inner try starts");

                System.out.println(5 / 0);// new ArithmetiException("/ by zero")

                System.out.println("Inner try ends");
            } catch (ArithmeticException e) {
                System.out.println("divide by zero is not allowed : Inner");
            }

        } catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed : Outer");
        }
    }
}