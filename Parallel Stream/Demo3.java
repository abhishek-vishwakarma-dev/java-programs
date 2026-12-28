import java.util.*;

public class Demo3 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4));

        list.stream()
                .map(x -> x * 2)
                .forEach(System.out::println);

    }
}
