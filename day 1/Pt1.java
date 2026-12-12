
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Pt1 {

    public static List<Integer> mostOccuring(List<Integer> input) {
        Map<Integer, Integer> counter = new TreeMap<>();
        for (int i : input) {
            counter.put(i, counter.getOrDefault(i, 0) + 1);
        }
        counter.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(3)
                .map(e -> e.getKey())
                .toList();
        return counter.entrySet()
                .stream()
                .sorted((a, b) -> a.getValue() - b.getValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
    }

    public static void main(String[] args) throws Exception {
        List<Integer> input = Files.readAllLines(Path.of("input.txt"))
                .stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .filter(x -> x != 0)
                .toList();
        List<Integer> result = mostOccuring(input);
        int a = result.get(0);
        int b = result.get(1);
        int c = result.get(2);
        System.out.println(a * b * c);
    }
}
