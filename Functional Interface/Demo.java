public class Demo {
    public static void main(String[] args) {
        Multiplication m = new Multiplication();
        int multi = m.Calculate(5, 4);
        System.out.println(multi);
    }
}

interface Calculator {
    int Calculate(int a, int b);
}

class Multiplication implements Calculator {
    @Override
    public int Calculate(int a, int b) {
        return a * b;
    }
}