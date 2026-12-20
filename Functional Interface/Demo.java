public class Demo {
    public static void main(String[] args) {

        // Addition a = new Addition();
        // int s = a.calculate(5, 10);
        // System.out.println(s);

        Calculator c = (a, b) -> a + b;
        int sum = c.calculate(3, 10);
        System.out.println(sum);

    }
}

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

class Addition implements Calculator {
    @Override
    public int calculate(int a, int b) {
        return a + b;
    }
}
