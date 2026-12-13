import java.util.*;
import java.util.stream.Collectors;

public class Demo2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1, 13, 15, 8));

        Set<Integer> set = list.stream()
                .filter(x -> x > 10)
                .map(x -> x * 2)
                .collect(Collectors.toSet());

        System.out.println(set);

        int sum = list.stream()
                .reduce(1, (a, b) -> a + b);

        System.out.println(sum);

        OptionalDouble avg = list.stream()
                .filter(x -> x > 5)
                .mapToInt(x -> x)
                .average();

        System.out.println(avg);
    }
}

// forEach(), forEachOrdered()
// toList()
// collect() --> Collector
// reduce() --> combine stream elements into single value
// count()
// findFirst() --> short circuting
// findAny()
// anyMatch() , allMatch(), noneMatch()
// sum(), average(), max(), min() --> primitive streams
