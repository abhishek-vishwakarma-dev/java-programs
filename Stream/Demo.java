import java.util.*;
import java.util.stream.Stream;

public class Demo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(2, 11, 14, 23, 30));

        list.stream()
                .filter(x -> x > 10)
                .map(x -> x * 2)
                .peek(System.out::println)
                .sorted()
                .skip(1)
                .distinct()
                .forEach(System.out::println);

        List<List<Integer>> list2 = List.of(List.of(1, 2), List.of(3, 4));

        list2.stream()
                .flatMap(y -> y.stream())
                .map(y -> y * 2)
                .forEach(System.out::println);

        Stream.iterate(1, x -> x + 1)
                .limit(10)
                .skip(5)
                .forEach(System.out::println);

    }
}

// filter()
// map()
// flatMap() --> flatening operation
// sorted() -> stateful
// distinct() --> keep uinique values (Hashing) --> stateful
// limit(), skip()
// peek() --> Debugging
