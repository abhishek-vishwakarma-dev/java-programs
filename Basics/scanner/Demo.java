package scanner;

public class Demo {
    public static void main(String[] args) {
        System.out.println("Hello");

        System.err.print("Bye");

        int age = -3;

        if (age < 0) {
            System.err.println("Invalid age");
        }
    }

}

// System class --> PrintStream out
// PrintStream --> println()

// err --> error
// out --> output