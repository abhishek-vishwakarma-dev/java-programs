import java.util.*;

public class Demo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(2, 3, 4, 5, 6, 7, 8));

        // Sequential Stream
        list.stream()
                .filter(x -> x > 5)
                .map(x -> x * 2)
                .forEach(System.out::println);

        // Parallel Stream
        list.parallelStream()
                .map(x -> x * 2)
                .forEach(System.out::println);
        // .forEachOrdered(System.out::println);
    }
}
