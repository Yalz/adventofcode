package day_1;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InventorySearcher {
    public static int productOfCommonIDs(Stream<String> ids) {
        return ids.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .map(Integer::parseInt)
                .limit(3)
                .reduce(1, (a, b) -> a * b);
    }

    public static int productOfLeastCommonIDs(Stream<String> ids) {
        return ids.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue())
                .map(Map.Entry::getKey)
                .map(Integer::parseInt)
                .limit(3)
                .reduce(1, (a, b) -> a * b);
    }
}
