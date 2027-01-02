public class Demo13 {
    public static void main(String[] args) {
        int age = 15;

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
    }
}

class InvalidAgeException extends RuntimeException {
    InvalidAgeException(String message) {
        super(message);
    }
}
