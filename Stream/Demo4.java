import java.util.*;

public class Demo4 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(2, 10, 14, 18, 24, 30));

        list.stream()
                .filter(x -> x > 10)
                .map(x -> x * 2)
                .forEach(System.out::println);

    }
}
