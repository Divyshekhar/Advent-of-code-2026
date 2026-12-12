
import java.nio.file.*;
import java.util.*;

class Pt2 {

    private static List<Integer> minOccurring(List<Integer> input) {
        Map<Integer, Integer> counter = new TreeMap<>();
        for (int val : input) {
            counter.put(val, counter.getOrDefault(val, 0) + 1);
        }
        return counter.entrySet()
                .stream()
                .sorted((a, b) -> a.getValue() - b.getValue())
                .limit(3)
                .map(e -> e.getKey())
                .toList();
    }

    public static void main(String[] args) throws Exception {
        List<Integer> input = Files.readAllLines(Path.of("input.txt"))
                .stream()
                .map(String::trim)
                .filter(e -> !e.isEmpty())
                .map(Integer::parseInt)
                .filter(x -> x != 0)
                .toList();
        List<Integer> result = minOccurring(input);
        int a = result.get(0);
        int b = result.get(1);
        int c = result.get(2);
        System.out.println(a * b * c);
    }
}
